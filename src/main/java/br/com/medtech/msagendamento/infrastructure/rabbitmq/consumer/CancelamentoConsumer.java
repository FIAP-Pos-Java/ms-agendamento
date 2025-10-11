package br.com.medtech.msagendamento.infrastructure.rabbitmq.consumer;

import br.com.medtech.msagendamento.core.controllers.ConsultaController;
import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.dtos.NotificacaoDTO;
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
public class CancelamentoConsumer {

    @Autowired
    DataRepository repository;

    private final NotificacaoPublisherService notificacaoPublisherService;

    public CancelamentoConsumer(NotificacaoPublisherService notificacaoPublisherService) {
        this.notificacaoPublisherService = notificacaoPublisherService;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_MEDTECH_CORE_CANCELADA)
    public void receberCancelamento(ConsultaDTO consultaDTO) {
        log.info("Solicitacao de cancelamento de consulta recebido: {}", consultaDTO);

        ConsultaController consultaController = ConsultaController.create(this.repository);
        ConsultaDTO consultaCanceladaDTO = consultaController.cancelarConsulta(consultaDTO);
        log.info("Consulta cancelada com sucesso: {}", consultaCanceladaDTO);

        NotificacaoDTO notificacaoDTO = ConsultaMapper.nototificacaoToConsultaDTO(consultaCanceladaDTO);

        this.notificacaoPublisherService.enviarNotificacaoCancelada(ConsultaMapper.nototificacaoToConsultaDTO(consultaDTO));
        log.info("Mensagem de cancelamento da consulta enviada para fila de notificacao com sucesso: {}", notificacaoDTO);
    }
}
