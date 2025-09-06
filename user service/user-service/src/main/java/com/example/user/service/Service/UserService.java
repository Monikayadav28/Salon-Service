package com.example.user.service.Service;

import com.example.user.service.Entity.User;
import com.example.user.service.Exception.UserException;

import java.util.List;

public interface UserService {
    User creaUser (User user);
    User getUser (User user);
    User getUserById(Long id ) throws UserException;
    List<User> getAllUsers();
    String deleteUserById(Long id) throws Exception;

    User updateUser(Long id , User user) throws UserException;
}
