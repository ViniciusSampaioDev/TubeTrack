package org.example.tubetrack.service;

import org.example.tubetrack.model.Tubo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class TuboService {
    private List<Tubo> tubos = new ArrayList<>();

    public Tubo criarTubo(String codigo, Double diametro, Double comprimento, String destino, String lote) {

        if (!codigo.matches("\\d{4}/\\d{2}(0[1-9]|[1-4][0-9]|5[0-3])")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Código do tubo inválido. Utilize o formato 0000/YYWW"
            );
        }

        String[] partesNovoCodigo = codigo.split("/");
        String sequenciaNova = partesNovoCodigo[0];

        for (Tubo tuboExistente : tubos) {
            String[] partesCodigoExistente = tuboExistente.getCodigo().split("/");
            String sequenciaExistente = partesCodigoExistente[0];

            if (sequenciaNova.equals(sequenciaExistente)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "Já existe um tubo cadastrado com esta sequência"
                );
            }
        }

        Tubo tubo = new Tubo(codigo, diametro, comprimento, destino, lote);
        tubos.add(tubo);
        return tubo;
    }

    public List<Tubo> listarTubos() {
        return tubos;
    }
}
