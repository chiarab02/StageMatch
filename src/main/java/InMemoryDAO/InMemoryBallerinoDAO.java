package InMemoryDAO;

import DAO.BallerinoDAO;
import model.Ballerino;

import java.util.ArrayList;
import java.util.List;

public class InMemoryBallerinoDAO implements BallerinoDAO {
      private final List<Ballerino> ballerini = new ArrayList<>();
      private int nextId = 1;

      @Override
      public void saveBallerino(Ballerino ballerino) {
          if (ballerino.getId() == 0) {
              ballerino.setId(nextId++);
          }
          ballerini.add(ballerino);
      }

    @Override
    public Ballerino getBallerino(int idBallerino) {
        for (Ballerino b : ballerini) {
            if (b.getId() == idBallerino) {
                return b;
            }
        }
        return null; //DAOEXCEPTION probabilemnte
    }
}
