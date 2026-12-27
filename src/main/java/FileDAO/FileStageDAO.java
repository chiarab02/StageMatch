package FileDAO;

import DAO.StageDAO;
import DAO.OrganizzatoreDAO;
import model.Stage;
import model.Organizzatore;
import enumerations.Livello;
import enumerations.StatoStage;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileStageDAO implements StageDAO {
    private static final String FILE_PATH = "data/stage.csv";

    private final List<Stage> cache = new ArrayList<>();
    private boolean cacheCaricata = false;

    private final OrganizzatoreDAO organizzatoreDAO;

    public FileStageDAO(OrganizzatoreDAO organizzatoreDAO) {
        this.organizzatoreDAO = organizzatoreDAO;
    }

    private void caricaCache() {
        List<Stage> stageCaricati = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            reader.readLine();
            String riga = reader.readLine();
            while (riga != null) {
                String[] campi = riga.split(";", -1);

                Stage stage = ricostruisciStage(campi);
                stageCaricati.add(stage);

                riga = reader.readLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException("Errore nella lettura degli stage", e);
        }

        cache.addAll(stageCaricati);
        cacheCaricata = true;
    }

    private Stage ricostruisciStage(String[] campi) {
        int id = Integer.parseInt(campi[0]);
        String titolo = campi[1];
        String insegnante = campi[2];
        String stile = campi[3];
        Livello livello = Livello.valueOf(campi[4]);
        LocalDateTime dataOra = LocalDateTime.parse(campi[5]);
        String luogo = campi[6];
        double costo = Double.parseDouble(campi[7]);
        int numMaxPartecipanti = Integer.parseInt(campi[8]);
        StatoStage stato = StatoStage.valueOf(campi[9]);

        int idOrganizzatore = Integer.parseInt(campi[10]);

        Organizzatore organizzatore = organizzatoreDAO.getOrganizzatore(idOrganizzatore);

        if (organizzatore == null) {
            throw new IllegalStateException("Organizzatore non trovato");
        }

        return new Stage(id, titolo, insegnante, stile,
                livello, dataOra, luogo, costo,
                numMaxPartecipanti, stato, organizzatore);
    }

    private int calcolaNextId() {
        int nextId = 1;
        for (Stage s : cache) {
            nextId = Math.max(nextId, s.getId() + 1);
        }

        return nextId;
    }

    @Override
    public List<Stage> findStageAttivi() {
        if (!cacheCaricata) {
            caricaCache();
        }

        List<Stage> stageAttivi = new ArrayList<>();

        for (Stage s : cache) {
            if (s.isAttivo()) {
                stageAttivi.add(s);
            }
        }
        return stageAttivi;
    }

    @Override
    public Stage getStage(int id) {
        if (!cacheCaricata) {
            caricaCache();
        }

        for (Stage s : cache) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null; //DAOEXCEPTION
    }

    @Override
    public void saveStage(Stage stage) {
        if (!cacheCaricata) {
            caricaCache();
        }

        int id = stage.getId();

        if (id == 0) {
            id = calcolaNextId();
        }

        String riga = id + ";" +
                stage.getTitolo() + ";" +
                stage.getInsegnante() + ";" +
                stage.getStile() + ";" +
                stage.getLivello().name() + ";" +
                stage.getDataOra() + ";" +
                stage.getLuogo() + ";" +
                stage.getCosto() + ";" +
                stage.getNumMaxPartecipanti() + ";" +
                stage.getStato().name() + ";" +
                stage.getOrganizzatore().getId();

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_PATH, true))) {

            writer.write(riga);
            writer.newLine();

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Errore nel salvataggio dello stage", e);
        }

        stage.setId(id);
        cache.add(stage);
    }
}