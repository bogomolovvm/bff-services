package org.example.bffservices;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderDTO {
    private Long id;
    private Long userID;
    private Long orderAmount;
    private String currency;
    private List<String> listOfOrders;
}
