package model;

import java.time.LocalDateTime;

public class Notifica {
    private int id;
    private String messaggio;
    private LocalDateTime data;
    private Utente destinatario;
    private Iscrizione iscrizione;
    private boolean letta;

    public Notifica(String messaggio, LocalDateTime data, Utente destinatario, Iscrizione iscrizione) {
        this.messaggio = messaggio;
        this.data = data;
        this.destinatario = destinatario;
        this.iscrizione = iscrizione;
        this.letta = false; //appena creata non è stata letta
    }

    public Notifica(int id, String messaggio, LocalDateTime data, Utente destinatario, Iscrizione iscrizione, boolean letta) {
        this.id = id;
        this.messaggio = messaggio;
        this.data = data;
        this.destinatario = destinatario;
        this.iscrizione = iscrizione;
        this.letta = letta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMessaggio() {
        return messaggio;
    }

    public void setMessaggio(String messaggio) {
        this.messaggio = messaggio;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public Utente getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Utente destinatario) {
        this.destinatario = destinatario;
    }

    public Iscrizione getIscrizione() {
        return iscrizione;
    }

    public void setIscrizione(Iscrizione iscrizione) {
        this.iscrizione = iscrizione;
    }

    public boolean isLetta() {
        return letta;
    }

    public void setLetta(boolean letta) {
        this.letta = letta;
    }
}
