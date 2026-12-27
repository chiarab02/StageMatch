package DAO;

import model.Iscrizione;
import java.util.List;

public interface IscrizioneDAO {

    void saveIscrizione(Iscrizione iscrizione);

    //int countIscritti(int idStage); //restituisce il numero di iscritti associati ad uno stage

    //cambiare stato dell'iscrizione
    void updateIscrizione(Iscrizione iscrizione);

    //recupero iscrizioni pendenti
    List<Iscrizione> getIscrizioniAttesa(int idStage);

    //per timer 7 giorni recupero tutte le iscrizioni che sono ancora in attesa
    List<Iscrizione> getIscrizioniAttesa();

    //recupero iscrizione con il suo id
    Iscrizione getIscrizione(int idIscrizione);

}