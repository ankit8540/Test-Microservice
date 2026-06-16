package com.user.userservice.service;

import com.user.userservice.model.User;

import java.util.List;

public interface UserService {

    List<User> findAllUser();

    User createUser(User user);

    User updateUser(User user, Long id );

    User findUserById(Long id);

    void deleteUserById(Long id);


}
