package br.com.medtech.msagendamento.infrastructure.rabbitmq.producer;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoPublisherService {

    private final RabbitTemplate rabbitTemplate;

    public AgendamentoPublisherService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarAgendamentoConsulta(NovaConsultaDTO novaConsultaDTO) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "", novaConsultaDTO);
    }

    public void cancelarAgendamentoConsulta(ConsultaDTO consultaDTO) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, "", consultaDTO);
    }
}
