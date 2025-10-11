package br.com.medtech.msagendamento.infrastructure.rabbitmq.consumer;

import br.com.medtech.msagendamento.core.controllers.ConsultaController;
import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.dtos.NotificacaoDTO;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import br.com.medtech.msagendamento.infrastructure.data.DataRepository;
import br.com.medtech.msagendamento.infrastructure.datamappers.ConsultaMapper;
import br.com.medtech.msagendamento.infrastructure.rabbitmq.producer.NotificacaoPublisherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AgendamentoConsumer {

    @Autowired
    DataRepository repository;

    private final NotificacaoPublisherService notificacaoPublisherService;

    public AgendamentoConsumer(NotificacaoPublisherService notificacaoPublisherService) {
        this.notificacaoPublisherService = notificacaoPublisherService;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_MEDTECH_CORE_AGENDADA)
    public void receberAgendamento(NovaConsultaDTO novaConsultaDTO) {
        log.info("Agendamento de consulta recebido: {}", novaConsultaDTO);

        ConsultaController consultaController = ConsultaController.create(this.repository);
        ConsultaDTO consultaDTO = consultaController.agendarConsulta(novaConsultaDTO);
        log.info("Consulta agendada com sucesso: {}", consultaDTO);

        NotificacaoDTO notificacaoDTO = ConsultaMapper.nototificacaoToConsultaDTO(consultaDTO);

        this.notificacaoPublisherService.enviarNotificacao(notificacaoDTO);
        log.info("Mensagem de agendamento da consulta enviada para fila de notificacao com sucesso: {}", notificacaoDTO);
    }
}
