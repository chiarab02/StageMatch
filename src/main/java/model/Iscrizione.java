package model;

import enumerations.StatoIscrizione;

import java.time.LocalDate;

public class Iscrizione {

    private int id;
    private LocalDate dataRichiesta;
    private Ballerino ballerino; //CAMBIA IDBALLERINO E ??NOME?? E ??LIVELLO??
    private Stage stage; //CAMBIA CON IDSTAGE
    private StatoIscrizione stato;

    public Iscrizione(LocalDate dataRichiesta, Ballerino ballerino, Stage stage) {
        this.dataRichiesta = dataRichiesta;
        this.ballerino = ballerino;
        this.stage = stage;
        this.stato = StatoIscrizione.IN_ATTESA; //perchè l'iscrizione deve prima essere approvata
    }

    public Iscrizione(int id, LocalDate dataRichiesta, Ballerino ballerino, Stage stage, StatoIscrizione stato) {
        this.id = id;
        this.dataRichiesta = dataRichiesta;
        this.ballerino = ballerino;
        this.stage = stage;
        this.stato = stato;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataRichiesta() {
        return dataRichiesta;
    }

    public void setDataRichiesta(LocalDate dataIscrizione) {
        this.dataRichiesta = dataIscrizione;
    }

    public Ballerino getBallerino() {
        return ballerino;
    }

    public void setBallerino(Ballerino ballerino) {
        this.ballerino = ballerino;
    }

    public Stage getStage() {
        return stage;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public StatoIscrizione getStato() {
        return stato;
    }

    public void setStato(StatoIscrizione stato) {
        this.stato = stato;
    }

    //verifico che l'iscrizione sia attiva ovvero confermata o in attesa,
    // quelle rifiutate non vanno utilizzate per verificare che ci siano posti disponibili
    public boolean isAttiva() {
        return stato == StatoIscrizione.CONFERMATA || stato == StatoIscrizione.IN_ATTESA;
    }
}