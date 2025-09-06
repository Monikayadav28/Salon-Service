package com.example.user.service.Service.imp;

import com.example.user.service.Entity.User;
import com.example.user.service.Exception.UserException;
import com.example.user.service.Respository.UserRepository;
import com.example.user.service.Service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;

    public UserServiceImp(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User creaUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUser(User user) {
        // यह method actually जरूरत नहीं है, लेकिन अगर रखना है तो एक user return नहीं बल्कि सभी users return करने चाहिए
        return user;
    }

    @Override
    public User getUserById(Long id) throws UserException {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public String deleteUserById(Long id) throws Exception {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new Exception("User not exists with id " + id));
        userRepository.delete(user);
        return "User deleted successfully";
    }

    @Override
    public User updateUser(Long id, User user) throws UserException {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id " + id));

        existingUser.setFullname(user.getFullname());
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setRole(user.getRole());
        existingUser.setUsername(user.getUsername());
        existingUser.setPassword(user.getPassword());

        return userRepository.save(existingUser);
    }
}
