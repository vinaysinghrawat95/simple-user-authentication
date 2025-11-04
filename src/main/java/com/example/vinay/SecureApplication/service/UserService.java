package com.example.vinay.SecureApplication.service;

import com.example.vinay.SecureApplication.dto.UserRequest;
import com.example.vinay.SecureApplication.dto.UserResponse;
import com.example.vinay.SecureApplication.model.Users;
import com.example.vinay.SecureApplication.repository.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepo repo;

//    public Users signUpUser(Users users) {
//        System.out.println("username : " + users.getUsername());
//        System.out.println("password : " + users.getPassword());
//        System.out.println("password : " + users.isActive());
//        return repo.save(users);
//    }

    public UserResponse signUpUser(UserRequest userRequest){
        Users users = new Users();
        users.setEmail(userRequest.getEmail());
        users.setUsername(userRequest.getUsername());
        users.setPassword(userRequest.getPassword());
        users.setActive(userRequest.isActive());

        Users savedUser = repo.save(users);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setEmail(savedUser.getEmail());
        response.setUsername(savedUser.getUsername());
        response.setActive(savedUser.isActive());

        return response;
    }

    public Users loginUser(Users users) {
        return repo.findByUsername(users.getUsername());
    }

    public List<UserResponse> getAllUser(){
        List<UserResponse> userResponse = new ArrayList<UserResponse>();
            List<Users> users = repo.findAll();

            for(Users user : users){
                UserResponse response = new UserResponse();
                response.setId(user.getId());
                response.setEmail(user.getEmail());
                response.setUsername(user.getUsername());
                response.setActive(user.isActive());

                userResponse.add(response);
        }
            return userResponse;
    }



}
