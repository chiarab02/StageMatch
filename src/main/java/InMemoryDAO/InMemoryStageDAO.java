package InMemoryDAO;

import DAO.StageDAO;
import model.Stage;
import java.util.ArrayList;
import java.util.List;

public class InMemoryStageDAO implements StageDAO {
    private final List<Stage> stageStorage = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void saveStage(Stage stage) {
        if (stage.getId() == 0) {
            stage.setId(nextId++);
        }
        stageStorage.add(stage);
    }

    @Override
    public List<Stage> findStageAttivi() {
        List<Stage> stageAttivi = new ArrayList<>();

        for (Stage stage : stageStorage) {
            if (stage.isAttivo()) {
                stageAttivi.add(stage);
            }
        }

        return stageAttivi;
    }

    @Override
    public Stage getStage(int id) {
        for (Stage stage : stageStorage) {
            if(stage.getId() == id) {
                return stage;
            }
        }
        return null;
    }

}
