package br.com.medtech.msagendamento.infrastructure.rabbitmq.consumer;

import br.com.medtech.msagendamento.core.controllers.ConsultaController;
import br.com.medtech.msagendamento.core.dtos.NovaConsultaDTO;
import br.com.medtech.msagendamento.infrastructure.configuration.RabbitMQConfig;
import br.com.medtech.msagendamento.infrastructure.data.DataRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoConsumer {

    @Autowired
    DataRepository repository;

    @RabbitListener(queues = RabbitMQConfig.QUEUE_AGENDAMENTO)
    public void receberAgendamento(NovaConsultaDTO novaConsultaDTO) {
        ConsultaController consultaController = ConsultaController.create(repository);
        consultaController.agendarConsulta(novaConsultaDTO);
    }
}
