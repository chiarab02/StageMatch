package DAO;

import model.Ballerino;

public interface BallerinoDAO {

    void saveBallerino(Ballerino ballerino);

    Ballerino getBallerino(int id);

}