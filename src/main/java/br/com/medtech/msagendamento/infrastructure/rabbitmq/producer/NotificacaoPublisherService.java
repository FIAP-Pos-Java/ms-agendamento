package br.com.medtech.msagendamento.infrastructure.rabbitmq.producer;

import br.com.medtech.msagendamento.infrastructure.dtos.NotificacaoDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificacaoPublisherService {

    private final RabbitTemplate rabbitTemplate;

    public NotificacaoPublisherService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarNotificacao(NotificacaoDTO notificacaoDTO) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_AGENDAMENTO, RabbitMQConfig.QUEUE_HISTORICO_AGENDADA, notificacaoDTO);
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_AGENDAMENTO, RabbitMQConfig.QUEUE_NOTIFICACAO_AGENDADA, notificacaoDTO);
    }

    public void enviarNotificacaoCancelada(NotificacaoDTO notificacaoDTO) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_AGENDAMENTO, RabbitMQConfig.QUEUE_HISTORICO_CANCELADA, notificacaoDTO);
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_AGENDAMENTO, RabbitMQConfig.QUEUE_NOTIFICACAO_CANCELADA, notificacaoDTO);
    }
}
