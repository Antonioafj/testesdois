package com.antonio.testedois.business;

import com.antonio.testedois.dtos.OrderRequest;
import com.antonio.testedois.dtos.OrderResponse;
import com.antonio.testedois.dtos.PatientTestRequestDTO;
import com.antonio.testedois.entities.OrderEntity;
import com.antonio.testedois.enums.StatusEnum;
import com.antonio.testedois.exceptions.InvalidRequestException;
import com.antonio.testedois.producer.OrderQueueProducer;
import com.antonio.testedois.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderBusiness {

    private final OrderRepository orderRepository;

    private final OrderQueueProducer orderQueueProducer;


    public OrderResponse processOrder(OrderRequest request) {
        validateRequest(request);

        OrderRequest orderRequest = new OrderRequest(
                request.patientId(),
                request.testCode(),
                request.priority()
        );


        PatientTestRequestDTO order = new PatientTestRequestDTO(
                orderRequest.patientId(),
                orderRequest.testCode(),
                orderRequest.priority(),
                StatusEnum.RECEIVED,
                LocalDateTime.now()
        );

        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setPatientId(order.patientId());
        orderEntity.setTestCode(order.testCode());
        orderEntity.setPriority(order.priority());
        orderEntity.setStatus(order.status());
        orderEntity.setCreatedAt(order.createdAt());

        orderRepository.save(orderEntity);

        OrderResponse response = new OrderResponse(
                orderEntity.getPatientId(),
                orderEntity.getTestCode(),
                orderEntity.getPriority(),
                orderEntity.getOrderId(),
                orderEntity.getStatus(),
                orderEntity.getCreatedAt()

        );

        orderQueueProducer.sentOrderToQueue(response);

        return response;

    }

    private void validateRequest(OrderRequest request) {
        if(
                request.patientId() == null || request.patientId().isBlank() ||
                        request.testCode() == null || request.testCode().isBlank() ||
                        request.priority() == null || request.priority().isBlank()

        ){
            throw new InvalidRequestException("patiendId, testCode, priority fields are required");
        }
    }
}
