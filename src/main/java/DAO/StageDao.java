package DAO;

import entity.Stage;
import java.util.List;

public interface StageDao {

    List<Stage> findStageAttivi();

    void saveStage(Stage stage);
}
