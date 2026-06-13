package org.example.bff;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class UserOrderAggregateDTO {
    private Long userId;
    private String fullName;
    private String deliveryAddress;
    private String phoneNumber;
    private String email;

    private Long orderId;
    private Long orderAmount;
    private String currency;
    private List<String> listOfOrders;
}
