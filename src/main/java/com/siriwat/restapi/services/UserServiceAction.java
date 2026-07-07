package com.siriwat.restapi.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.siriwat.restapi.entity.User;
import com.siriwat.restapi.repository.UserRepository;

@Service
public class UserServiceAction implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceAction(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User findById(String id) {
        Optional<User> result = userRepository.findById(id);
        return result
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with id " + id));
    }

    @Override
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }

}