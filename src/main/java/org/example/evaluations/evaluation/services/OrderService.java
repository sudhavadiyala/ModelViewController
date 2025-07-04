package org.example.evaluations.evaluation.services;

import org.example.evaluations.evaluation.models.Order;
import org.example.evaluations.evaluation.models.OrderStatus;
import org.example.evaluations.evaluation.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class OrderService implements IOrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order createOrder(Long customerId, Double totalAmount) {
        Order o = new Order();
        o.setId(UUID.randomUUID());
        o.setTotalAmount(totalAmount);
        o.setCustomerId(customerId);
        o.setStatus(OrderStatus.CREATED);
        o.setCreatedAt(new Date());
        o.setLastUpdatedAt(new Date());
        orderRepository.save(o);
        
        return o;
    }

    @Override
    public Boolean deleteOrder(UUID orderId) {
      //Add your implementation here and return result rather than returning false
      return orderRepository.remove(orderId);
    }
}