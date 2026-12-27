package model;

import enumerations.Livello;
import enumerations.StatoStage;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Stage {

    private int id;
    private String titolo;
    private String insegnante;
    private String stile;
    private Livello livello;
    private LocalDateTime dataOra;
    private String luogo; // per ora va bene cosi poi vedro con la sala
    private double costo;
    private int numMaxPartecipanti;
    private StatoStage stato;
    private Organizzatore organizzatore;
    private final List<Iscrizione> iscrizioni;

    public Stage(String titolo, String insegnante, String stile, Livello livello, LocalDateTime dataOra, String luogo, double costo, int numMaxPartecipanti, Organizzatore organizzatore) {
        this.titolo = titolo;
        this.insegnante = insegnante;
        this.stile = stile;
        this.livello = livello;
        this.dataOra = dataOra;
        this.luogo = luogo;
        this.costo = costo;
        this.numMaxPartecipanti = numMaxPartecipanti;
        this.stato = StatoStage.BOZZA;
        this.organizzatore = organizzatore;
        this.iscrizioni = new ArrayList<>();
    }

    public Stage(int id, String titolo, String insegnante, String stile, Livello livello, LocalDateTime dataOra, String luogo, double costo, int numMaxPartecipanti, StatoStage stato, Organizzatore organizzatore) {
        this.id = id;
        this.titolo = titolo;
        this.insegnante = insegnante;
        this.stile = stile;
        this.livello = livello;
        this.dataOra = dataOra;
        this.luogo = luogo;
        this.costo = costo;
        this.numMaxPartecipanti = numMaxPartecipanti;
        this.stato = stato;
        this.organizzatore = organizzatore;
        this.iscrizioni = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getInsegnante() {
        return insegnante;
    }

    public void setInsegnante(String insegnante) {
        this.insegnante = insegnante;
    }

    public String getStile() {
        return stile;
    }

    public void setStile(String stile) {
        this.stile = stile;
    }

    public Livello getLivello() {
        return livello;
    }

    public void setLivello(Livello livello) {
        this.livello = livello;
    }

    public LocalDateTime getDataOra() {
        return dataOra;
    }

    public void setDataOra(LocalDateTime dataOra) {
        this.dataOra = dataOra;
    }

    public String getLuogo() {
        return luogo;
    }

    public void setLuogo(String luogo) {
        this.luogo = luogo;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public int getNumMaxPartecipanti() {
        return numMaxPartecipanti;
    }

    public void setNumMaxPartecipanti(int numMaxPartecipanti) {
        this.numMaxPartecipanti = numMaxPartecipanti;
    }

    public StatoStage getStato() {
        return stato;
    }

    public void setStato(StatoStage stato) {
        this.stato = stato;
    }

    public Organizzatore getOrganizzatore() {
        return organizzatore;
    }

    public void setOrganizzatore(Organizzatore organizzatore) {
        this.organizzatore = organizzatore;
    }

    public boolean isAttivo(){
        return stato == StatoStage.ATTIVO;
    }

    public boolean haPostiDisponibili() {
        int postiOccupati = 0;
        for(Iscrizione i : iscrizioni) {
            if(i.isAttiva()) {
                postiOccupati++;
            }
        }
        return postiOccupati < numMaxPartecipanti;
    }

    public boolean isIscritto(Ballerino b) {
        for(Iscrizione i : iscrizioni) {
            if(i.isAttiva() && i.getBallerino().getId() == b.getId()) {
                return true;
            }
        }
        return false;
    }

    public void aggiungiIscrizione(Iscrizione i) {
        this.iscrizioni.add(i);
    }
}