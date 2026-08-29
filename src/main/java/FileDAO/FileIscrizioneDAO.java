package FileDAO;

import DAO.IscrizioneDAO;
import entity.Iscrizione;

import java.io.*;
//ALCUNE COSE FORSE LE POSSO FARE CON GLI STEREAM

public class FileIscrizioneDAO implements IscrizioneDAO {
    private static final String FILE_PATH = "data/iscrizioni.txt";

    @Override
    public void saveIscrizione(Iscrizione iscrizione) {
        if (iscrizione.getId() == 0) {
            iscrizione.setId(getNextId());
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(formatIscrizione(iscrizione));
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @Override
    public int countIscritti(int idStage) {
        int count = 0;
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return count;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String riga;
            while ((riga = reader.readLine()) != null) {
                String[] dati = riga.split("\\|");
                int id = Integer.parseInt(dati[3]);
                if (id == idStage) {
                    count++;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return count;

    }

    private String formatIscrizione(Iscrizione iscrizione) {
        return iscrizione.getId() + "|" + iscrizione.getDataIscrizione() + "|" + iscrizione.getBallerino().getId() + "|" + iscrizione.getStage().getId();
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
