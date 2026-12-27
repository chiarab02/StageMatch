package FileDAO;

import DAO.OrganizzatoreDAO;
import model.Organizzatore;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileOrganizzatoreDAO implements OrganizzatoreDAO {
    private static final String FILE_PATH = "data/organizzatori.csv";

    private final List<Organizzatore> cache = new ArrayList<>();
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
                //creo l'organizzatore
                Organizzatore organizzatore = new Organizzatore(id, nome, cognome, email, password, numeroTelefono);
                //aggiungo l'organizzatore nella cache
                cache.add(organizzatore);

                riga = reader.readLine();
            }

            cacheCaricata = true;

        } catch (IOException e) {
            throw new IllegalStateException("Errore nella lettura degli organizzatori", e);
        }
    }

    @Override
    public Organizzatore getOrganizzatore(int idOrganizzatore) {
        if (!cacheCaricata) {
            caricaCache();
        }

        for (Organizzatore o : cache) {
            if (o.getId() == idOrganizzatore) {
                return o;
            }
        }
        return null; //DAOEXCEPTION
    }

    @Override
    public void saveOrganizzatore(Organizzatore organizzatore) {
        if (!cacheCaricata) {
            caricaCache();
        }

        int id = organizzatore.getId();

        if (id == 0) {
            id = calcolaNextId();
        }

        String riga = id + ";" +
                organizzatore.getNome() + ";" +
                organizzatore.getCognome() + ";" +
                organizzatore.getEmail() + ";" +
                organizzatore.getPassword() + ";" +
                organizzatore.getNumeroTelefono();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(riga);
            writer.newLine();

        } catch (IOException e) {
            throw new IllegalStateException("Errore nel salvataggio dell'organizzatore", e);
        }

        organizzatore.setId(id);
        cache.add(organizzatore);
    }

    private int calcolaNextId() {
        int nextId = 1;
        for (Organizzatore o : cache) {
            nextId = Math.max(nextId, o.getId() + 1);
        }

        return nextId;
    }
}
