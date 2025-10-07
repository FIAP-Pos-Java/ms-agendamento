package br.com.medtech.msagendamento.infrastructure.rabbitmq.consumer;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoConsumer {

    /*@RabbitListener(queues = RabbitMQConfig.QUEUE_AGENDAMENTO)
    public void receberAgendamento(ConsultaDTO consultaDTO) {
        // Lógica para processar a mensagem recebida
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_CANCELAMENTO)
    public void receberCancelamento(ConsultaDTO consultaDTO) {
        // Lógica para processar a mensagem recebida
    }*/
}
