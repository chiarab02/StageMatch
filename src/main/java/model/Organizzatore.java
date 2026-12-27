package model;

public class Organizzatore extends Utente{

    public Organizzatore(String nome, String cognome, String email, String password, String numeroTelefono) {
        super(nome, cognome, email, password, numeroTelefono);
    }

    public Organizzatore(int id, String nome, String cognome, String email, String password, String numeroTelefono) {
        super(id, nome, cognome, email, password, numeroTelefono);
    }
}
