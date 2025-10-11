package br.com.medtech.msagendamento.infrastructure.configuration;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String EXCHANGE_CORE = "consultas.core.exchange";

    public static final String QUEUE_MEDTECH_CORE_AGENDADA = "consulta.medtech.core.agendada.queue";
    public static final String QUEUE_MEDTECH_CORE_CANCELADA = "consulta.medtech.core.cancelada.queue";

    public static final String ROUTING_KEY_MEDTECH_CORE_AGENDADA = "consulta.medtech.core.agendada";
    public static final String ROUTING_KEY_MEDTECH_CORE_CANCELADA = "consulta.medtech.core.cancelada";

    public static final String EXCHANGE_AGENDAMENTO = "agendamento.exchange";
    public static final String EXCHANGE_CANCELAMENTO = "cancelamento.exchange";

    public static final String QUEUE_NOTIFICACAO_AGENDADA = "consulta.notificacao.agendada.queue";
    public static final String QUEUE_NOTIFICACAO_CANCELADA = "consulta.notificacao.cancelada.queue";

    public static final String QUEUE_HISTORICO_AGENDADA = "consulta.historico.agendada.queue";
    public static final String QUEUE_HISTORICO_CANCELADA = "consulta.historico.cancelada.queue";

    @Bean
    public DirectExchange consultasExchange() {
        return new DirectExchange(EXCHANGE_CORE);
    }

    @Bean
    public FanoutExchange agendamentosExchange() {
        return new FanoutExchange(EXCHANGE_AGENDAMENTO);
    }

    @Bean
    public FanoutExchange cancelamentosExchange() {
        return new FanoutExchange(EXCHANGE_CANCELAMENTO);
    }

    @Bean
    public Queue queueNotificacaoAgendada() {
        return new Queue(QUEUE_NOTIFICACAO_AGENDADA, true);
    }

    @Bean
    public Queue queueNotificacaoCancelada() {
        return new Queue(QUEUE_NOTIFICACAO_CANCELADA, true);
    }

    @Bean
    public Queue queueHistoricoAgendada() {
        return new Queue(QUEUE_HISTORICO_AGENDADA, true);
    }

    @Bean
    public Queue queueHistoricoCancelada() {
        return new Queue(QUEUE_HISTORICO_CANCELADA, true);
    }

    @Bean
    public Queue queueMedtechCoreAgendada() {
        return new Queue(QUEUE_MEDTECH_CORE_AGENDADA, true);
    }

    @Bean
    public Queue queueMedtechCoreCancelada() {
        return new Queue(QUEUE_MEDTECH_CORE_CANCELADA, true);
    }

    @Bean
    public Binding bindingNotificacaoAgendada(Queue queueNotificacaoAgendada, FanoutExchange agendamentosExchange) {
        return BindingBuilder.bind(queueNotificacaoAgendada).to(agendamentosExchange);
    }

    @Bean
    public Binding bindingNotificacaoCancelada(Queue queueNotificacaoCancelada, FanoutExchange cancelamentosExchange) {
        return BindingBuilder.bind(queueNotificacaoCancelada).to(cancelamentosExchange);
    }

    @Bean
    public Binding bindingHistoricoAgendada(Queue queueHistoricoAgendada, FanoutExchange agendamentosExchange) {
        return BindingBuilder.bind(queueHistoricoAgendada).to(agendamentosExchange);
    }

    @Bean
    public Binding bindingHistoricoCancelada(Queue queueHistoricoCancelada, FanoutExchange cancelamentosExchange) {
        return BindingBuilder.bind(queueHistoricoCancelada).to(cancelamentosExchange);
    }

    @Bean
    public Binding bindingMedtechCoreAgendada(Queue queueMedtechCoreAgendada, DirectExchange consultasExchange) {
        return BindingBuilder.bind(queueMedtechCoreAgendada)
                .to(consultasExchange)
                .with(ROUTING_KEY_MEDTECH_CORE_AGENDADA);
    }

    @Bean
    public Binding bindingMedtechCoreCancelada(Queue queueMedtechCoreCancelada, DirectExchange consultasExchange) {
        return BindingBuilder.bind(queueMedtechCoreCancelada)
                .to(consultasExchange)
                .with(ROUTING_KEY_MEDTECH_CORE_CANCELADA);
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
