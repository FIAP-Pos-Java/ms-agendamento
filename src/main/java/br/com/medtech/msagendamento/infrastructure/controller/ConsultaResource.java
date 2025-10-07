package br.com.medtech.msagendamento.infrastructure.controller;

import br.com.medtech.msagendamento.core.controllers.ConsultaController;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.data.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/consultas")
public class ConsultaResource {

    @Autowired
    DataRepository repository;

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Void> agendarConsulta(@RequestBody NovaConsultaDTO novaConsulta) {
        ConsultaController consultaController = ConsultaController.create(repository);
        consultaController.agendarConsulta(novaConsulta);
        return ResponseEntity.status(201).build();
    }
}
