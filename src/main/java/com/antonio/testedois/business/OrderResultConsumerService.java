package com.antonio.testedois.business;


import com.antonio.testedois.dtos.OrderResultEvent;
import com.antonio.testedois.entities.OrderEntity;
import com.antonio.testedois.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderResultConsumerService {

    private final OrderRepository repository;

    public void  orderResultConsumer(OrderResultEvent resultEvent){

        OrderEntity order = repository.findById(resultEvent.orderId()).orElseThrow();

        order.setStatus(resultEvent.status());

        repository.save(order);

        System.out.println("Status salvo no banco: " + order.getStatus());
    }


}
