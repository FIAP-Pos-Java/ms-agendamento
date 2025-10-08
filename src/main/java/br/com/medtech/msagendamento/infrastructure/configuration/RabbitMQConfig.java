package br.com.medtech.msagendamento.infrastructure.configuration;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "notificacao.agendamento.exchange";
    public static final String QUEUE_NOTIFICACAO = "notificacao.agendamento.queue";
    public static final String QUEUE_AGENDAMENTO = "agendamento.consulta.queue";
    public static final String QUEUE_CANCELAMENTO = "cancelamento.consulta.queue";

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue notificacaoQueue() {
        return new Queue(QUEUE_NOTIFICACAO, true);
    }

    @Bean
    public Queue agendamentoQueue() {
        return new Queue(QUEUE_AGENDAMENTO, true);
    }

    @Bean
    public Queue cancelamentoQueue() {
        return new Queue(QUEUE_CANCELAMENTO, true);
    }

    @Bean
    public Binding notificacaoBinding(Queue notificacaoQueue, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(notificacaoQueue).to(fanoutExchange);
    }

    @Bean
    public Binding agendamentoBinding(Queue agendamentoQueue, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(agendamentoQueue).to(fanoutExchange);
    }

    @Bean
    public Binding cancelamentoBinding(Queue cancelamentoQueue, FanoutExchange fanoutExchange) {
        return BindingBuilder.bind(cancelamentoQueue).to(fanoutExchange);
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jacksonMessageConverter());
        return rabbitTemplate;
    }

    @Bean
    public Jackson2JsonMessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
