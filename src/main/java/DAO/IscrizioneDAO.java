package DAO;

import entity.Iscrizione;

public interface IscrizioneDAO {

    void saveIscrizione(Iscrizione iscrizione);

    int countIscritti(int idStage); //restituisce il numero di iscritti associati ad uno stage
}
