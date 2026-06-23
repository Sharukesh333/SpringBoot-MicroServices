package com.example.app.Student.DTO;

import com.example.app.Student.Model.UserRole;
import lombok.Data;

@Data
public class StudentRequest {
    private String fname;
    private String lname;
    private String phone;
    private String email;
    private UserRole role;
    private AddressDTO address;
}
