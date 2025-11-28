package org.example;

import org.example.dto.OrderDto;
import org.example.events.NewOrderEventProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final NewOrderEventProducer newOrderEventProducer;

    public OrderController(NewOrderEventProducer newOrderEventProducer) {
        this.newOrderEventProducer = newOrderEventProducer;
    }

    @PostMapping
    public String createOrder(
        @RequestBody OrderDto orderDto
    ) {
        var id = newOrderEventProducer.sendNewOrderEvent(orderDto);
        return "Pedido criado e mensagem publicada com ID " + id;
    }
}
