package com.admin.adminservice.service;

import com.admin.adminservice.client.User;
import com.admin.adminservice.feingClient.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {
    @Autowired
    UserClient userClient;

    public List<User> getAllUsers() {
        return userClient.getAllUsers();
    }
}
