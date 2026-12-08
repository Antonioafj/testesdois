//package com.antonio.testedois.configs;
//
//import org.springframework.amqp.core.Binding;
//import org.springframework.amqp.core.BindingBuilder;
//import org.springframework.amqp.core.DirectExchange;
//import org.springframework.amqp.core.Queue;
//import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class RabbitMqTopologyConfig {

//    @Value("${app.rabbitmq.queue}")
//    private String queueName;
//
//    @Value("${app.rabbitmq.exchange}")
//    private String exchangeName;
//
//    @Value("${app.rabbitmq.routingkey}")
//    private String routingKey;
//
//    @Bean
//    public Queue patientTestQueue() {
//        return new Queue(queueName, true);
//    }
//
//    @Bean
//    public DirectExchange patientTestExchange(){
//        return new DirectExchange(exchangeName);
//    }
//
//    @Bean
//    public Binding patientTestBinding(Queue patientTestQueue,
//                                      DirectExchange patientTestExchange){
//        return BindingBuilder
//                .bind(patientTestQueue)
//                .to(patientTestExchange)
//                .with(routingKey);
////    }
//
//    @Bean
//    public JacksonJsonMessageConverter messageConverter() {
//        return new JacksonJsonMessageConverter();
//    }
//}
