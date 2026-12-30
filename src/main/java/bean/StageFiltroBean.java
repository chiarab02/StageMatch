package bean;

import enumerations.Livello;

import java.time.LocalDate;

public class StageFiltroBean {

    private String stile;
    private Livello livello;
    private LocalDate data;
    private String luogo;

    public String getStile() {
        return stile;
    }

    public Livello getLivello() {
        return livello;
    }

    public LocalDate getData() {
        return data;
    }

    public String getLuogo() {
        return luogo;
    }

    public void setStile(String s){
        if(s == null || s.isBlank()){
            this.stile = null;
        } else {
            this.stile = s.trim();
        }
    }

    public void setLivello(Livello l){
        this.livello = l;
    }

    public void setData(LocalDate d) {
        this.data = d;
    }

    public void setLuogo(String l){
        if(l == null || l.isBlank()){
            this.luogo = null;
        } else {
            this.luogo = l.trim();
        }
    }

}
