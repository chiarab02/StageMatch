package FileDAO;

import DAO.StageDao;
import entity.Stage;
import entity.StatoStage;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class FileStageDAO implements StageDao {
    private static final String FILE_PATH = "data/stages.txt";

    @Override
    public void saveStage(Stage stage) {
// FORSE SI PUO FARE IN MODO LEGGERMENTE DIVERSO GUARDA SMART GARAGE SUPPLIERS
        if (stage.getId() == 0) {
            stage.setId(getNextId());
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(formatStage(stage));
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Stage> findStageAttivi() {
        List<Stage> stageAttivi = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String riga;
            while((riga = reader.readLine()) != null) {
                Stage s = parseStage(riga);
                if(s.isAttivo()) {
                    stageAttivi.add(s);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return stageAttivi;
    }

    private String formatStage(Stage stage) {
        return stage.getId() + "|" + stage.getTitolo() + "|" + stage.getInsegnante() + "|" + stage.getStile() + "|" + stage.getLivello() + "|" + stage.getData() + "|" + stage.getOrario() + "|" + stage.getLuogo() + "|" + stage.getCosto() + "|" + stage.getNumMaxPartecipanti() + "|" + stage.getStato();
    }

    private Stage parseStage(String riga) {
//FORSE POTREBBE SERVIRE UN TRY CATCH
        String[] dati = riga.split("\\|");

        int id = Integer.parseInt(dati[0]);
        String titolo = dati[1];
        String insegnante = dati[2];
        String stile = dati[3];
        String livello = dati[4];
        LocalDate data = LocalDate.parse(dati[5]);
        LocalTime orario = LocalTime.parse(dati[6]);
        String luogo = dati[7];
        double costo = Double.parseDouble(dati[8]);
        int numMaxPartecipanti = Integer.parseInt(dati[9]);
        StatoStage stato = StatoStage.valueOf(dati[10]);

        return new Stage(id, titolo, insegnante, stile, livello, data, orario, luogo, costo, numMaxPartecipanti, stato);
    }

    private int getNextId() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return 1;
        }
        int maxId = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String riga;
            while ((riga = reader.readLine()) != null) {
                String[] dati = riga.split("\\|", 2);
                int id = Integer.parseInt(dati[0]);
                if (id > maxId) {
                    maxId = id;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return maxId + 1;
    }

}
