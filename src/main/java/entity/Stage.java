package entity;

import java.time.LocalDate;
import java.time.LocalTime;

public class Stage {

    private int id;
    private String titolo;
    private String insegnante;
    private String stile;
    private String livello;
    private LocalDate data;
    private LocalTime orario;
    private String luogo;
    private double costo;
    private int numMaxPartecipanti;
    private StatoStage stato;

    public Stage(int id, String titolo, String insegnante, String stile, String livello, LocalDate data, LocalTime orario, String luogo, double costo, int numMaxPartecipanti, StatoStage stato) {
        this.id = id;
        this.titolo = titolo;
        this.insegnante = insegnante;
        this.stile = stile;
        this.livello = livello;
        this.data = data;
        this.orario = orario;
        this.luogo = luogo;
        this.costo = costo;
        this.numMaxPartecipanti = numMaxPartecipanti;
        this.stato = stato;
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

    public String getLivello() {
        return livello;
    }

    public void setLivello(String livello) {
        this.livello = livello;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getOrario() {
        return orario;
    }

    public void setOrario(LocalTime orario) {
        this.orario = orario;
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

    public boolean isAttivo(){
        return stato == StatoStage.ATTIVO;
    }

    public boolean haPostiDisponbili(int numeroIscritti) {
        return numeroIscritti < numMaxPartecipanti;
    }
}