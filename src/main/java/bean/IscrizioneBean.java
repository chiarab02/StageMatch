package bean;

import enumerations.Livello;
import enumerations.StatoIscrizione;

import java.time.LocalDate;

public class IscrizioneBean {

    private int id;
    private LocalDate dataRichiesta;
    private int idBallerino;
    private String nomeBallerino;
    private String cognomeBallerino;
    private Livello livelloBallerino;
    private int idStage;
    private String titoloStage;
    private StatoIscrizione stato;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataRichiesta() {
        return dataRichiesta;
    }

    public void setDataRichiesta(LocalDate dataRichiesta) {
        this.dataRichiesta = dataRichiesta;
    }

    public int getIdBallerino() {
        return idBallerino;
    }

    public void setIdBallerino(int idBallerino) {
        this.idBallerino = idBallerino;
    }

    public String getNomeBallerino() {
        return nomeBallerino;
    }

    public void setNomeBallerino(String nomeBallerino) {
        this.nomeBallerino = nomeBallerino;
    }

    public String getCognomeBallerino() {
        return cognomeBallerino;
    }

    public void setCognomeBallerino(String cognomeBallerino) {
        this.cognomeBallerino = cognomeBallerino;
    }

    public Livello getLivelloBallerino() {
        return livelloBallerino;
    }

    public void setLivelloBallerino(Livello livelloBallerino) {
        this.livelloBallerino = livelloBallerino;
    }

    public int getIdStage() {
        return idStage;
    }

    public void setIdStage(int idStage) {
        this.idStage = idStage;
    }

    public String getTitoloStage() {
        return titoloStage;
    }

    public void setTitoloStage(String titoloStage) {
        this.titoloStage = titoloStage;
    }

    public StatoIscrizione getStato() {
        return stato;
    }

    public void setStato(StatoIscrizione stato) {
        this.stato = stato;
    }
}
