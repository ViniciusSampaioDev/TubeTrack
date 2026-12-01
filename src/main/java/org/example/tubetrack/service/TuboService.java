package org.example.tubetrack.service;

import org.example.tubetrack.model.Placa;
import org.example.tubetrack.model.Sensor;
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

    public Tubo buscarTubo(String codigoProcurado){

        for (Tubo tubo : tubos) {

            if (tubo.getCodigo().equals(codigoProcurado)) {
                return tubo;
            }
        }

        throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Tubo não encontrado"
        );
    }


    public void adicionarSensor(Tubo tubo, Sensor sensorNovo) {

        if (sensorNovo.getCor() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A cor do sensor é obrigatória"
            );
        }

        if(sensorNovo.getLote() == null || sensorNovo.getSerie() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Lote e número de serie são obrigatórios"
            );
        }


        if(!sensorNovo.getCor().equals("Preto") &&
                !sensorNovo.getCor().equals("Verde") &&
                !sensorNovo.getCor().equals("Azul") &&
                !sensorNovo.getCor().equals("Vermelho")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cor inválida, Utilize Preto, Verde, Azul, Vermelho"
            );
        }


        int quantidadeSensores = tubo.getSensores().size();

        if (quantidadeSensores >= 4) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "O tubo já possui quatro sensores"
            );

        }


        for(Sensor sensorExistente : tubo.getSensores()) {

            if(sensorExistente.getCor().equals(sensorNovo.getCor())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Já existe um sensor dessa cor"
                );
            }

            if (!sensorExistente.getLote().equals(sensorNovo.getLote())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Os sensores devem conter o mesmo lote"
                );
            }

            if (sensorExistente.getSerie().equals(sensorNovo.getSerie())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Já existe um sensor com esse número de série"
                );
            }
        }

        tubo.getSensores().add(sensorNovo);
    }

    public void cadastrarSensor(String codigo, Sensor sensorNovo) {
        Tubo tuboEncontrado = buscarTubo(codigo);
        adicionarSensor(tuboEncontrado, sensorNovo);
    }

    public void adicionarPlaca(Tubo tubo, Placa placaNova) {

        if(placaNova == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Os dados da placa são obrigatórios"
            );
        }

        if(tubo.getPlaca() != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "O tubo já possui uma placa cadastrada"
            );
        }


        if(placaNova.getLote() == null || placaNova.getSerie() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Número de lote e série devem ser informados"
            );
        }

        tubo.setPlaca(placaNova);
    }

    public void cadastrarPlaca(String codigo, Placa placaNova) {
        Tubo tuboEncontrado = buscarTubo(codigo);
        adicionarPlaca(tuboEncontrado, placaNova);

    }
}
