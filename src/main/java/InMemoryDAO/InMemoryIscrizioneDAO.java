package InMemoryDAO;

import DAO.IscrizioneDAO;
import enumerations.StatoIscrizione;
import model.Iscrizione;

import java.util.ArrayList;
import java.util.List;

public class InMemoryIscrizioneDAO implements IscrizioneDAO  {

    private final List<Iscrizione> iscrizioniStorage = new ArrayList<>(); //creo la lista che contiene le iscrizioni durante la demo in memory
    private int nextId = 1;

    @Override
    public void saveIscrizione(Iscrizione iscrizione) {
        if(iscrizione.getId() ==0) {
            iscrizione.setId(nextId++);
        }
        iscrizioniStorage.add(iscrizione);
    }

    /*@Override
    public int countIscritti(int idStage){
        int count = 0;
        for (Iscrizione iscrizione : iscrizioniStorage) {
            if(iscrizione.getStage().getId() == idStage){
                count++;
            }
        }
        return count;

        /* OPPURE return (int) iscrizioniStorage.stream()
        .filter(iscrizione -> iscrizione.getStage().getId() == idStage)
        .count();
    }*/

    @Override
    public Iscrizione getIscrizione(int idIscrizione) {
        for(Iscrizione i : iscrizioniStorage) {
            if(i.getId() == idIscrizione) {
                return i;
            }
        }
        return null; //DAOEXCEPTION probabilmente !!!!!!
    }

    @Override
    public void updateIscrizione(Iscrizione iscrizione) {
        //per ora vuoto dubbiooooooooooooooooo
    }

    @Override
    public List<Iscrizione> getIscrizioniAttesa(int idStage) {
        List<Iscrizione> iscrizioniAttesa = new ArrayList<>();

        for(Iscrizione i : iscrizioniStorage) {
            if(i.getStato() == StatoIscrizione.IN_ATTESA && i.getStage().getId() == idStage) {
                iscrizioniAttesa.add(i);
            }
        }
        return iscrizioniAttesa;
    }

    @Override
    public List<Iscrizione> getIscrizioniAttesa() {
        List<Iscrizione> iscrizioniAttesa = new ArrayList<>();

        for(Iscrizione i : iscrizioniStorage) {
            if(i.getStato() == StatoIscrizione.IN_ATTESA) {
                iscrizioniAttesa.add(i);
            }
        }
        return iscrizioniAttesa;
    }

}
