package com.example.vinay.SecureApplication.controller;

import com.example.vinay.SecureApplication.model.Users;
import com.example.vinay.SecureApplication.service.UserService;
import lombok.AllArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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
    public ResponseEntity<Users> signup(@RequestBody Users users){
       return new ResponseEntity<>(service.signUpUser(users), HttpStatus.OK);
    }


    @PostMapping("/login")
    public ResponseEntity<String> checkUserAuth(@RequestBody Users users){
         Users users1 = service.loginUser(users);
         if(users1 != null && users1.getPassword().equals(users.getPassword())){
             return new ResponseEntity<>("Access Granted", HttpStatus.ACCEPTED);
         }else{
             return new ResponseEntity<>("Access Denied", HttpStatus.UNAUTHORIZED);
         }
    }



}
