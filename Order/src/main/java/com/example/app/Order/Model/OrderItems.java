//package com.example.app.Order.Model;
//
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.math.BigDecimal;
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Entity
//public class OrderItems {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private  Long id;
//    @ManyToOne
//    @JoinColumn(name = "product_id",nullable = false)
//    private String product;
//    private Integer Quantity;
//    private BigDecimal  price;
//    @ManyToOne
//    @JoinColumn(name = "order_id",nullable = false)
//    @JsonIgnore
//    private Order order;
//}

package com.example.app.Order.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class OrderItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //from Product service
    private Long productId;
    private Integer quantity;
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    @JsonIgnore
    private Order order;
}