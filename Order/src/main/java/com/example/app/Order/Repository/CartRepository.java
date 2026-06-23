package com.example.app.Order.Repository;

import com.example.app.Order.Model.CartItem;
//import com.example.app.Order.Model.Product;
//import com.example.app.Order.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<CartItem,Long> {

    CartItem findByStudentIdAndProductId(
            String studentId,
            String productId
    );

    List<CartItem> findByStudentId(
            String studentId
    );

    void deleteByStudentId(String studentId);
}
