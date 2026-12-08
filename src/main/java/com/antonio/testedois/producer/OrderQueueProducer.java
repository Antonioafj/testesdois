package com.antonio.testedois.producer;

import com.antonio.testedois.dtos.OrderResponse;
import com.antonio.testedois.enums.StatusEnum;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;

@FeignClient(name = "consumer", url= "http://localhost:8082/api/orders")
public interface OrderQueueProducer {

//    private final RabbitTemplate rabbitTemplate;
//
//    @Value("${app.rabbitmq.exchange}")
//    private String exchange;
//
//    @Value("${app.rabbitmq.routingkey}")
//    private String routingKey;
//
//    public OrderQueueProducer(RabbitTemplate rabbitTemplate){
//        this.rabbitTemplate = rabbitTemplate;
//    }

    @PostMapping("/result")
    void sentOrderToQueue(@RequestBody OrderResponse response);
    //{
//        OrderResponse updated = new OrderResponse(
//                response.patientId(),
//                response.testCode(),
//                response.priority(),
//                response.orderId(),
//                StatusEnum.QUEUED,
//                LocalDateTime.now()
//        );
//
//        rabbitTemplate.convertAndSend(exchange, routingKey, updated);
//        System.out.println("Mensagem enviada com sucesso para a fila paciente: " + updated);
   // }
}
