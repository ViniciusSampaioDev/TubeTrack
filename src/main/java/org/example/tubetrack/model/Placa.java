package org.example.tubetrack.model;

public class Placa {

    private Integer lote;
    private Integer serie;

    public Placa() {}

    public Placa(Integer lote, Integer serie) {
        this.lote = lote;
        this.serie = serie;
    }

    public Integer getLote() {
        return lote;
    }

    public Integer getSerie() {
        return serie;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public void setSerie(Integer serie) {
        this.serie = serie;
    }
}
