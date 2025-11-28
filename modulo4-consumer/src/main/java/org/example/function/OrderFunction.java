package org.example.function;

import org.example.function.dto.Order;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
public class OrderFunction {
    @Bean
    public Consumer<Order> orderConsumer() {
        return order -> {
            System.out.println("Mensagem recebida: " + order);
        };
    }
}
