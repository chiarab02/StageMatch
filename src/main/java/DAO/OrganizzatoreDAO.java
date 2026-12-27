package DAO;

import model.Organizzatore;

public interface OrganizzatoreDAO {

    void saveOrganizzatore(Organizzatore organizzatore);

    Organizzatore getOrganizzatore(int idOrganizzatore);
}
