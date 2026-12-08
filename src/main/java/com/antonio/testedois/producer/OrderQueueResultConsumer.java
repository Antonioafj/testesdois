//package com.antonio.testedois.producer;
//
//import com.antonio.testedois.business.OrderResultConsumerService;
//import com.antonio.testedois.dtos.OrderResultEvent;
//import lombok.RequiredArgsConstructor;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class OrderQueueResultConsumer {
//
//    private final OrderResultConsumerService result;
//
//    @RabbitListener(queues = "${app.rabbitmq.result.queue}")
//    public void receiveOrderResultFromQueue(OrderResultEvent resultEvent){
//
//
//        System.out.println("Order ID recebido: " + resultEvent.orderId());
//        System.out.println("Status recebido: " + resultEvent.status());
//
//
//        result.orderResultConsumer(resultEvent);
//
//        System.out.println("=== Atualizado O status no banco ===");
//
//
//    }
//}
