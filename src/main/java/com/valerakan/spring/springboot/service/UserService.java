package com.valerakan.spring.springboot.service;



import com.valerakan.spring.springboot.entity.User;

import java.util.List;

public interface UserService {

    List<User> getAllUsers();

    void saveUser(User user);

    User getUser(Long id);

    void deleteUser(Long id);
}
