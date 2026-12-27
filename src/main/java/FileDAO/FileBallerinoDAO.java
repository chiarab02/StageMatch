package FileDAO;

import DAO.BallerinoDAO;
import enumerations.Livello;
import model.Ballerino;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileBallerinoDAO implements BallerinoDAO {
    private static final String FILE_PATH = "data/ballerini.csv";
    private final List<Ballerino> cache = new ArrayList<>();
    private boolean cacheCaricata = false;

    private void caricaCache() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            reader.readLine();
            String riga = reader.readLine();
            while (riga != null) {
                String[] campi = riga.split(";", -1);
                int id = Integer.parseInt(campi[0]);
                String nome = campi[1];
                String cognome = campi[2];
                String email = campi[3];
                String password = campi[4];
                String numeroTelefono = campi[5];
                Livello livello = Livello.valueOf(campi[6]);
                //creo il ballerino
                Ballerino ballerino = new Ballerino(id, nome, cognome, email, password, numeroTelefono, livello);
                //aggiungo il ballerino nella cache
                cache.add(ballerino);
                riga = reader.readLine();
            }
            cacheCaricata = true;
        } catch (IOException e) {
            throw new IllegalStateException("Errore nella lettura dei ballerini", e);
        }
    }

    @Override
    public Ballerino getBallerino(int idBallerino) {
        if (!cacheCaricata) {
            caricaCache();
        }

        for (Ballerino b : cache) {
            if (b.getId() == idBallerino) {
                return b;
            }
        }
        return null; //DAOEXCEPTION
    }

    @Override
    public void saveBallerino(Ballerino ballerino) {
        if (!cacheCaricata) {
            caricaCache();
        }

        int id = ballerino.getId();

        if (id == 0) {
            id = calcolaNextId();
        }

        String riga = id + ";" +
                ballerino.getNome() + ";" +
                ballerino.getCognome() + ";" +
                ballerino.getEmail() + ";" +
                ballerino.getPassword() + ";" +
                ballerino.getNumeroTelefono() + ";" +
                ballerino.getLivello().name();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(riga);
            writer.newLine();
        } catch (IOException e) {
            throw new IllegalStateException("Errore nel salvataggio del ballerino", e);
        }

        ballerino.setId(id);
        cache.add(ballerino);
    }

    private int calcolaNextId() {
        int nextId = 1;

        for (Ballerino b : cache) {
            nextId = Math.max(nextId, b.getId() + 1);
        }
        return nextId;
    }
}