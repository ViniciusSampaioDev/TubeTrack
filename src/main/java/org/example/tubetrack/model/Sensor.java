package org.example.tubetrack.model;

public class Sensor {

    private String cor;
    private Integer lote;
    private Integer serie;

    public Sensor(){}

    public Sensor(String cor, Integer lote, Integer serie) {
        this.cor = cor;
        this.lote = lote;
        this.serie = serie;
    }

    public String getCor() {
        return cor;
    }

    public Integer getLote() {
        return lote;
    }

    public Integer getSerie() {
        return serie;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public void setSerie(Integer serie) {
        this.serie = serie;
    }

}
