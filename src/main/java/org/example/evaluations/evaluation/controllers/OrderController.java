package org.example.evaluations.evaluation.controllers;

import java.util.UUID;

import org.example.evaluations.evaluation.dtos.OrderRequestDto;
import org.example.evaluations.evaluation.models.Order;
import org.example.evaluations.evaluation.services.IOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {

    @Autowired
    private IOrderService orderService;

    //Please add APIs here
    @PostMapping("/order")
    public Order createOrder(@RequestBody OrderRequestDto rDto) {
        return orderService.createOrder(rDto.getCustomerId(), rDto.getTotalAmount());
    }

    @DeleteMapping("/order/{orderUuid}")
    public Boolean deleteOrder(@PathVariable UUID orderUuid) {
        return orderService.deleteOrder(orderUuid);
    }
}