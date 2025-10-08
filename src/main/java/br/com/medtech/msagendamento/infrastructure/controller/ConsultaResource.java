package br.com.medtech.msagendamento.infrastructure.controller;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.rabbitmq.producer.AgendamentoPublisherService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/consultas")
public class ConsultaResource {

    private final AgendamentoPublisherService agendamentoPublisherService;

    public ConsultaResource(AgendamentoPublisherService agendamentoPublisherService) {
        this.agendamentoPublisherService = agendamentoPublisherService;
    }

    @PostMapping(
            path = "/agendar",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Void> agendarConsulta(@RequestBody NovaConsultaDTO novaConsulta) {
        this.agendamentoPublisherService.enviarAgendamentoConsulta(novaConsulta);
        return ResponseEntity.status(201).build();
    }

    @PostMapping(
            path = "/cancelar",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Void> cancelarConsulta(@RequestBody ConsultaDTO consultaDTO) {
        this.agendamentoPublisherService.cancelarAgendamentoConsulta(consultaDTO);
        return ResponseEntity.status(204).build();
    }

    /*@Autowired
    DataRepository repository;

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Void> agendarConsulta(@RequestBody NovaConsultaDTO novaConsulta) {
        ConsultaController consultaController = ConsultaController.create(repository);
        consultaController.agendarConsulta(novaConsulta);
        return ResponseEntity.status(201).build();
    }*/
}
