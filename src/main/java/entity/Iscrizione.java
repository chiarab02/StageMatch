package entity;

import java.time.LocalDate;

public class Iscrizione {

    private int id;
    private LocalDate dataIscrizione;
    private Ballerino ballerino;
    private Stage stage;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDataIscrizione() {
        return dataIscrizione;
    }

    public void setDataIscrizione(LocalDate dataIscrizione) {
        this.dataIscrizione = dataIscrizione;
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
}