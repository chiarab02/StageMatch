package InMemoryDAO;

import DAO.OrganizzatoreDAO;
import model.Organizzatore;
import java.util.ArrayList;
import java.util.List;

public class InMemoryOrganizzatoreDAO implements OrganizzatoreDAO {

    private final List<Organizzatore> organizzatori = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void saveOrganizzatore(Organizzatore organizzatore) {
        if (organizzatore.getId() == 0) {
            organizzatore.setId(nextId++);
        }
        organizzatori.add(organizzatore);
    }

    @Override
    public Organizzatore getOrganizzatore(int idOrganizzatore) {
        for (Organizzatore o : organizzatori) {
            if (o.getId() == idOrganizzatore) {
                return o;
            }
        }
        return null; //DAOEXCEPTION probabilmente
    }
}
