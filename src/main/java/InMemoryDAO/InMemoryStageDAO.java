package InMemoryDAO;

import DAO.StageDao;
import entity.Stage;
import java.util.ArrayList;
import java.util.List;

public class InMemoryStageDAO implements StageDao {
    private final List<Stage> stageStorage = new ArrayList<>();
    private int nextId = 1;

    @Override
    public List<Stage> findStageDisponibili() {
        // TODO: verificare anche la disponibilità dei posti
        return null;
    }

    @Override
    public void saveStage(Stage stage) {
        if (stage.getId() == 0) {
            stage.setId(nextId++);
        }
        stageStorage.add(stage);
    }

    public List<Stage> findStageAttivi() {
        List<Stage> stageAttivi = new ArrayList<>();

        for (Stage stage : stageStorage) {
            if (stage.isAttivo()) {
                stageAttivi.add(stage);
            }
        }

        return stageAttivi;
    }

}
