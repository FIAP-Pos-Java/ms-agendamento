package br.com.medtech.msagendamento.infrastructure.configuration;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_AGENDAMENTO = "agendamento.consulta.queue";
    public static final String QUEUE_CANCELAMENTO = "agendamento.cancelamento.queue";
    public static final String EXCHANGE_NAME = "notificacao.agendamento.exchange";
    public static final String QUEUE_NOTIFICACAO = "notificacao.agendamento.queue";

    @Bean
    public FanoutExchange fanoutExchange() {
        return new FanoutExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue notificacaoQueue() {
        return new Queue(QUEUE_NOTIFICACAO, true);
    }

    @Bean
    public Binding notificacaoBinding(FanoutExchange fanoutExchange, Queue notificacaoQueue) {
        return BindingBuilder.bind(notificacaoQueue).to(fanoutExchange);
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
