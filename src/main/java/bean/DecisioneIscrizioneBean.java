package bean;

public class DecisioneIscrizioneBean {
    private int idIscrizione;
    private boolean accettata;

    public int getIdIscrizione() {
        return idIscrizione;
    }

    public boolean isAccettata() {
        return accettata;
    }

    public void setIdIscrizione(int idIscrizione) {
        if (idIscrizione < 0) {
            throw new IllegalArgumentException("ID iscrizione non valido");
        }
        this.idIscrizione = idIscrizione;
    }

    public void setAccettata(boolean accettata) {
        this.accettata = accettata;
    }
}
