package com.example.vinay.SecureApplication.service;

import com.example.vinay.SecureApplication.model.Users;
import com.example.vinay.SecureApplication.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepo repo;

    public Users signUpUser(Users users) {
        System.out.println("username : " + users.getUsername());
        System.out.println("password : " + users.getPassword());
        System.out.println("password : " + users.isActive());
        return repo.save(users);
    }

    public Users loginUser(Users users) {
        return repo.findByUsername(users.getUsername());
    }


}
