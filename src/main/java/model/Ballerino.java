package model;

import enumerations.Livello;

public class Ballerino extends Utente {

    private Livello livello;

    public Ballerino(String nome, String cognome, String email, String password, String numeroTelefono, Livello livello) {
        super(nome, cognome, email, password, numeroTelefono);
        this.livello = livello;
    }

    public Ballerino(int id, String nome, String cognome, String email, String password, String numeroTelefono, Livello livello) {
        super(id, nome, cognome, email, password, numeroTelefono);
        this.livello = livello;
    }

    public Livello getLivello() {
        return livello;
    }

    public void setLivello(Livello livello) {
        this.livello = livello;
    }
}