package com.example.vinay.SecureApplication.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse{

    private int id;
    private String email;
    private String username;
    private boolean active;



}
