package com.LoginRegistration.Basic.Project.service;

import com.LoginRegistration.Basic.Project.entity.User;
import org.springframework.stereotype.Service;


public interface AuthService {

    public  String registerUser(User user);

    public boolean loginUser(String username,String password);
}
