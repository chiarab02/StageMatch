package FileDAO;

import DAO.StageDao;
import entity.Stage;

public class FileStageDAO implements StageDao {
    private static final String FILE_PATH = "data/stages.txt";

    @Override
    public void saveStage(Stage stage) {
        String riga = formatStage(stage);


    }

    private String formatStage(Stage stage) {
        return stage.getId() + "|" + stage.getTitolo() + "|" + stage.getInsegnante() + "|" + stage.getStile() + "|" + stage.getLivello() + "|" + stage.getData() + "|" + stage.getOrario() + "|" + stage.getLuogo() + "|" + stage.getCosto() + "|" + stage.getNumMaxPartecipanti() + "|" + stage.getStato();
    }

}
