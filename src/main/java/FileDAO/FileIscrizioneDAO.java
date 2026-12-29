package FileDAO;

import DAO.BallerinoDAO;
import DAO.IscrizioneDAO;
import DAO.StageDAO;
import enumerations.StatoIscrizione;
import model.Ballerino;
import model.Iscrizione;
import model.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileIscrizioneDAO implements IscrizioneDAO {
    private static final String FILE_PATH = "data/iscrizioni.csv";

    private final List<Iscrizione> cache = new ArrayList<>();
    private boolean cacheCaricata = false;

    private final BallerinoDAO ballerinoDAO;
    private final StageDAO stageDAO;

    public FileIscrizioneDAO(BallerinoDAO ballerinoDAO, StageDAO stageDAO) {
        this.ballerinoDAO = ballerinoDAO;
        this.stageDAO = stageDAO;
    }

    public void inizializzaCache() {
        if (!cacheCaricata) {
            caricaCache();
        }
    }

    private void caricaCache() {
        List<Iscrizione> iscrizioniCaricate = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {

            reader.readLine();
            String riga = reader.readLine();

            while (riga != null) {
                String[] campi = riga.split(";", -1);

                Iscrizione iscrizione = ricostruisciIscrizione(campi);
                iscrizioniCaricate.add(iscrizione);

                riga = reader.readLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Errore nella lettura delle iscrizioni", e);
        }

        cache.addAll(iscrizioniCaricate);
        //devo gestire e aggiungere anche le iscrizioni alla lista all'interno dello stage
        for (Iscrizione i : iscrizioniCaricate) {
            i.getStage().aggiungiIscrizione(i);
        }
        cacheCaricata = true;
    }

    private Iscrizione ricostruisciIscrizione(String[] campi) {
        int id = Integer.parseInt(campi[0]);
        LocalDate dataRichiesta = LocalDate.parse(campi[1]);
        int idBallerino = Integer.parseInt(campi[2]);
        int idStage = Integer.parseInt(campi[3]);
        StatoIscrizione stato = StatoIscrizione.valueOf(campi[4]);

        Ballerino ballerino = ballerinoDAO.getBallerino(idBallerino);
        Stage stage = stageDAO.getStage(idStage);

        if (ballerino == null || stage == null) {
            throw new IllegalStateException("Ballerino o stage non trovato");
        }

        return new Iscrizione(id, dataRichiesta, ballerino, stage, stato);
    }

    @Override
    public Iscrizione getIscrizione(int idIscrizione) {
        if (!cacheCaricata) {
            caricaCache();
        }

        for (Iscrizione i : cache) {
            if (i.getId() == idIscrizione) {
                return i;
            }
        }
        return null; //DAOException
    }

    @Override
    public List<Iscrizione> getIscrizioniAttesa(int idStage) {
        if (!cacheCaricata) {
            caricaCache();
        }

        List<Iscrizione> iscrizioniAttesa = new ArrayList<>();

        for (Iscrizione i : cache) {
            if (i.getStato() == StatoIscrizione.IN_ATTESA
                    && i.getStage().getId() == idStage) {
                iscrizioniAttesa.add(i);
            }
        }
        return iscrizioniAttesa;
    }

    @Override
    public List<Iscrizione> getIscrizioniAttesa() {
        if (!cacheCaricata) {
            caricaCache();
        }

        List<Iscrizione> iscrizioniAttesa = new ArrayList<>();

        for (Iscrizione i : cache) {
            if (i.getStato() == StatoIscrizione.IN_ATTESA) {
                iscrizioniAttesa.add(i);
            }
        }

        return iscrizioniAttesa;
    }

    @Override
    public void saveIscrizione(Iscrizione iscrizione) {
        if (!cacheCaricata) {
            caricaCache();
        }

        int id = iscrizione.getId();

        if (id == 0) {
            id = calcolaNextId();
        }

        String riga = id + ";" +
                iscrizione.getDataRichiesta() + ";" +
                iscrizione.getBallerino().getId() + ";" +
                iscrizione.getStage().getId() + ";" +
                iscrizione.getStato().name();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(riga);
            writer.newLine();
        } catch (IOException e) {
            throw new IllegalStateException("Errore nel salvataggio dell'iscrizione", e);
        }

        iscrizione.setId(id);
        cache.add(iscrizione);
    }

    private int calcolaNextId() {
        int nextId = 1;

        for (Iscrizione i : cache) {
            nextId = Math.max(nextId, i.getId() + 1);
        }
        return nextId;
    }

    @Override
    public void updateIscrizione(Iscrizione iscrizione) {
        if (!cacheCaricata) {
            caricaCache();
        }
        if (!cache.contains(iscrizione)) {
            throw new IllegalArgumentException("Iscrizione non trovata");
        }
        riscriviFile();
    }

    private void riscriviFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write("id;dataRichiesta;idBallerino;idStage;stato");
            writer.newLine();

            for (Iscrizione i : cache) {
                String riga = i.getId() + ";" +
                        i.getDataRichiesta() + ";" +
                        i.getBallerino().getId() + ";" +
                        i.getStage().getId() + ";" +
                        i.getStato().name();
                writer.write(riga);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IllegalStateException("Errore nell'aggiornamento delle iscrizioni", e);
        }
    }
}