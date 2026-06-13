package org.example.bffservices;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private final HashMap<Long, OrderDTO> orders = new HashMap<>();

    public OrderRepository() {
        var order = OrderDTO.builder()
                .id(1001L)
                .userID(1L)
                .orderAmount(1000L)
                .currency("rub")
                .listOfOrders(List.of("test1", "test2", "test3"))
                .build();
        orders.put(1L, order);
    }

    public Optional<OrderDTO> findById(Long userID) {
        return Optional.of(orders.get(userID));
    }
}
