package com.example.app.Order.Controller;

import com.example.app.Order.Model.CartItem;
import com.example.app.Order.Repository.CartRepository;
import com.example.app.Order.Service.CartService;
import com.example.app.Order.dto.CartRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("/post")
    public ResponseEntity<String>addCart(@RequestHeader("X-User-ID")String studentId,
                                          @RequestBody CartRequest request){
        if(!cartService.addCart(studentId,request)){
            return ResponseEntity.badRequest().body("Product is Out of Stock or User not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/del/{productId}")
    public ResponseEntity<String> removeCart(@RequestHeader("X-User-ID")String studentId,@PathVariable String productId ){
        boolean deleted =cartService.deleteItemFromCart(studentId,productId);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Item Removed from cart");
    }


    @GetMapping("/get")
    public ResponseEntity<List<CartItem>> getAllCartItems(@RequestHeader("X-User-ID")String studentId){
        return ResponseEntity.ok(cartService.getAllCartItems(studentId));
    }

}
