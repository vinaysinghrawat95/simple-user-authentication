package com.example.vinay.SecureApplication.controller;

import com.example.vinay.SecureApplication.dto.UserLoginRequest;
import com.example.vinay.SecureApplication.dto.UserRequest;
import com.example.vinay.SecureApplication.dto.UserResponse;
import com.example.vinay.SecureApplication.model.Users;
import com.example.vinay.SecureApplication.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService service;

    @GetMapping("/")
    public String greet(){
        return "Hello World";
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signup(@RequestBody UserRequest userRequest){
        return new ResponseEntity<>(service.signupUser(userRequest), HttpStatus.OK);
    }

    @GetMapping("/allUsers")
    public List<UserResponse> getAllUsers(){
        return service.getAllUser();
    }


    @PostMapping("/login")
    public String checkUserAuth(@RequestBody UserLoginRequest userLoginRequest){
        return service.loginUser(userLoginRequest);
         }


}
