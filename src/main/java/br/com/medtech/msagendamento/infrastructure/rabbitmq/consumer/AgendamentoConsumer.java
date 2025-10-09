package br.com.medtech.msagendamento.infrastructure.rabbitmq.consumer;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.dtos.NotificacaoDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import br.com.medtech.msagendamento.infrastructure.rabbitmq.producer.NotificacaoPublisherService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoConsumer {
    private  final NotificacaoPublisherService notificacaoPublisherService;

    public AgendamentoConsumer(NotificacaoPublisherService notificacaoPublisherService) {
        this.notificacaoPublisherService = notificacaoPublisherService;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_MEDTECH_CORE_AGENDADA)
    public void receberAgendamento(ConsultaDTO consultaDTO) {
        notificacaoPublisherService.enviarNotificacao(new NotificacaoDTO(
                consultaDTO.pacienteId(),
                consultaDTO.medicoId(),
                consultaDTO.dataConsulta(),
                consultaDTO.status()
        ));
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_MEDTECH_CORE_CANCELADA)
    public void receberCancelamento(ConsultaDTO consultaDTO) {
        notificacaoPublisherService.enviarNotificacaoCancelada(new NotificacaoDTO(
                consultaDTO.pacienteId(),
                consultaDTO.medicoId(),
                consultaDTO.dataConsulta(),
                consultaDTO.status()
        ));
    }
}
