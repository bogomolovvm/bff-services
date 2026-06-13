package org.example.bff;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/site-bff/user")
public class BFFController {

    @GetMapping("/{userID}")
    public UserOrderAggregateDTO orderAndUserByUserID(@PathVariable Long userID) {
        RestClient restClient = RestClient.create();

        String userServiceUrl = "http://user-service:8080/api/users/";
        UserDTO user = restClient.get()
                .uri(userServiceUrl + userID)
                .retrieve()
                .body(UserDTO.class);

        String orderServiceUrl = "http://order-service:8080/api/orders/by-user/";
        OrderDTO order = restClient.get()
                .uri(orderServiceUrl + userID)
                .retrieve()
                .body(OrderDTO.class);

        UserOrderAggregateDTO result = UserOrderAggregateDTO.builder()
                .userId(user.getId())
                .fullName(user.getFullName())
                .deliveryAddress(user.getDeliveryAddress())
                .phoneNumber(user.getPhoneNumber())
                .email(user.getEmail())
                .orderId(order.getId())
                .orderAmount(order.getOrderAmount())
                .currency(order.getCurrency())
                .listOfOrders(order.getListOfOrders())
                .build();

        return result;
    }
}
