package com.mwananchigo.loanservice.config;

import com.mwananchigo.loanservice.shared.constants.Constants;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.retry.RejectAndDontRequeueRecoverer;
import org.springframework.amqp.rabbit.config.RetryInterceptorBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            MessageConverter messageConverter) {

        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter);
        factory.setDefaultRequeueRejected(false);
        factory.setAdviceChain(
                RetryInterceptorBuilder.stateless()
                        .maxAttempts(3)
                        .recoverer(new RejectAndDontRequeueRecoverer())
                        .build()
        );

        return factory;
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }

    @Bean
    public Queue loanRepaymentRequestQueue() {
        return new Queue(Constants.LOAN_REPAYMENT_REQUEST_QUEUE, true);
    }

    @Bean
    public Queue customerScoreCardQueue() {
        return new Queue(Constants.SCORE_CARD_QUEUE, true);
    }

    @Bean
    public Queue smsQueue() {
        return new Queue(Constants.SMS_QUEUE, true);
    }

    @Bean
    public Queue telegramQueue() {
        return new Queue(Constants.TELEGRAM_QUEUE, true);
    }

    @Bean
    public Queue deviceLookupQueue() {
        return new Queue(Constants.DEVICE_LOOKUP_QUEUE, true);
    }

    @Bean
    public Queue externalRepaymenResultQueue() {
        return new Queue(Constants.EXTERNAL_REPAYMENT_RESULT_QUEUE, true);
    }
}

