package DAO;

import model.Stage;
import java.util.List;

public interface StageDAO {

    List<Stage> findStageAttivi();

    Stage getStage(int id);

    void saveStage(Stage stage); //non so se serve
}
