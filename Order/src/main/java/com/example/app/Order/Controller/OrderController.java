package com.example.app.Order.Controller;

import com.example.app.Order.Service.OrderService;
import com.example.app.Order.dto.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/post")
//    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("X-User-ID") String studentId) {
//        return orderService.createOrder(studentId).map(
//                orderResponse -> ResponseEntity.status(HttpStatus.CREATED)
//                        .body(orderResponse)).orElseGet(() -> ResponseEntity.badRequest().build());
//    }
    public ResponseEntity<?> createOrder(@RequestHeader("X-User-ID") String studentId) {
        System.out.println("ORDER USER = " + studentId);
        Optional<OrderResponse> order = orderService.createOrder(studentId);
        if (order.isPresent()) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(order.get());
        }
            return ResponseEntity.badRequest()
                    .body("Order creation failed");
    }

}
