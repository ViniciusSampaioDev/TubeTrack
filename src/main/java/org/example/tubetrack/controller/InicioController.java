package org.example.tubetrack.controller;


import org.example.tubetrack.model.Placa;
import org.example.tubetrack.model.Sensor;
import org.example.tubetrack.model.Tubo;
import org.springframework.web.bind.annotation.*;
import org.example.tubetrack.service.TuboService;

import java.util.List;

@RestController
public class InicioController {

    private TuboService tuboService;

    public InicioController(TuboService tuboService) {
        this.tuboService = tuboService;
    }

    @GetMapping("/tubos/buscar")
    public Tubo consultarTubo(@RequestParam String codigo) {
        return tuboService.buscarTubo(codigo);
    }

    @GetMapping("/api/status")
    public String inicio() {
        return "TubeTrack - Sistema de Rastreabilidade Industrial";
    }

    @PostMapping("/tubos")
    public Tubo cadastrarTubo(@RequestBody Tubo tubo) {
        return tuboService.criarTubo(
                tubo.getCodigo(),
                tubo.getDiametro(),
                tubo.getComprimento(),
                tubo.getDestino(),
                tubo.getLote()
        );
    }

    @GetMapping("/tubos")
    public List<Tubo> listarTubos() {
        return tuboService.listarTubos();
    }

    @PostMapping("/sensores")
    public void cadastrarSensor(
            @RequestParam String codigo,
            @RequestBody Sensor sensorNovo) {
        tuboService.cadastrarSensor(codigo, sensorNovo);
    }

    @PostMapping("/placas")
    public void cadastrarPlaca(
            @RequestParam String codigo,
            @RequestBody Placa placaNova) {
        tuboService.cadastrarPlaca(codigo, placaNova);
    }
}
