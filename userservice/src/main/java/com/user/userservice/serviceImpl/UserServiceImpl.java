package com.user.userservice.serviceImpl;

import com.user.userservice.model.User;
import com.user.userservice.repository.UserRepository;
import com.user.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public List<User> findAllUser() {
        List<User> users = userRepository.findAll();
        return users;
    }

    @Override
    public User createUser(User user) {
        User savedUser = userRepository.save(user);
        return savedUser;
    }

    @Override
    public User updateUser(User user, Long id) {
        User user1 = userRepository.findById(id).orElse(null);
       if(user1!=null){
           user1.setUsername(user.getUsername());
           user1.setPassword(user.getPassword());
           user1.setEmail(user.getEmail());
           user1.setPhone(user.getPhone());
           return userRepository.save(user1);
       }

       return null;
    }

    @Override
    public User findUserById(Long id) {
        User user = userRepository.findById(id).orElse(null);
        return user;
    }

    @Override
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
}
