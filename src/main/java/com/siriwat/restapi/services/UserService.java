package com.siriwat.restapi.services;

import java.util.List;

import com.siriwat.restapi.entity.User;

public interface UserService {
    User save(User user);

    List<User> getAllUser();

    User findById(String id);

    void deleteById(String id);
}
