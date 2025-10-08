package br.com.medtech.msagendamento.infrastructure.rabbitmq.consumer;

import br.com.medtech.msagendamento.core.dtos.ConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CancelamentoConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE_CANCELAMENTO)
    public void receberCancelamento(ConsultaDTO consultaDTO) {
        System.out.println("Mensagem recebida na fila de cancelamento: " + consultaDTO);
    }
}
