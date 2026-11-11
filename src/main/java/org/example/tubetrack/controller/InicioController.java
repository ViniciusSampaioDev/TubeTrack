package org.example.tubetrack.controller;


import org.example.tubetrack.model.Tubo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.tubetrack.service.TuboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
public class InicioController {
    @Autowired
    private TuboService tuboService;

    @GetMapping("/")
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
}
