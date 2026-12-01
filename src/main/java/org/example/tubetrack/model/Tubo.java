package org.example.tubetrack.model;

import java.util.ArrayList;
import java.util.List;

public class Tubo {

    private Placa placa;

    private String codigo;
    private double diametro;
    private double comprimento;
    private String destino;
    private String lote;

    private List<Sensor> sensores =  new ArrayList<>();

    public Tubo() {
    }

    public Tubo(String codigo, double diametro, double comprimento, String destino, String lote) {
        this.codigo = codigo;
        this.diametro = diametro;
        this.comprimento = comprimento;
        this.destino = destino;
        this.lote = lote;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getDiametro() {
        return diametro;
    }

    public double getComprimento() {
        return comprimento;
    }

    public String getDestino() {
        return destino;
    }

    public String getLote() {
        return lote;
    }

    public Placa getPlaca() {
        return placa;
    }

    public void setPlaca(Placa placa) {
        this.placa = placa;
    }

    public List<Sensor> getSensores() {
        return sensores;
    }
}


