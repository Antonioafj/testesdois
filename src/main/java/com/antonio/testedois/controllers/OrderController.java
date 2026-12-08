package com.antonio.testedois.controllers;

import com.antonio.testedois.business.OrderBusiness;
import com.antonio.testedois.business.OrderResultConsumerService;
import com.antonio.testedois.dtos.OrderRequest;
import com.antonio.testedois.dtos.OrderResponse;
import com.antonio.testedois.dtos.OrderResultEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderResultConsumerService orderResultConsumerService;

    @Autowired
    private OrderBusiness orderBusiness;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request){
        
       OrderResponse response = orderBusiness.processOrder(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/result")
    public ResponseEntity<String> receiveOrderConsumer(@RequestBody OrderResultEvent orderResultEvent){

        System.out.println("CONTROLLER RECEBEU: " + orderResultEvent);

        orderResultConsumerService.orderResultConsumer(orderResultEvent);

        return ResponseEntity.ok("Status recebido");
    }

}
