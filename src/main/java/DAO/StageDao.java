package DAO;

import entity.Stage;
import java.util.List;

public interface StageDao {

    List<Stage> findStageDisponibili();

    void saveStage(Stage stage);
}
