package com.LoginRegistration.Basic.Project.service;

import com.LoginRegistration.Basic.Project.entity.User;
import com.LoginRegistration.Basic.Project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService{

    @Autowired
    UserRepository userRepository;


    @Override
    public String registerUser(User user) {
        if (userRepository.findByUsername(user.getUsername()) !=null){
            return "Username is Already Exist";
        }
        userRepository.save(user);
        return "User Register Successfully";
    }

    @Override
    public boolean loginUser(String username, String password) {
        User user=userRepository.findByUsername(username);
        return user!=null && user.getUsername().equals(password);
    }
}