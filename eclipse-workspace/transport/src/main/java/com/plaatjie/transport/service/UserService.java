package com.plaatjie.transport.service;

import com.plaatjie.transport.model.User;
import com.plaatjie.transport.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User register(User user) {
        return repository.save(user);
    }

    public boolean login(String username, String password) {

        User found =
                repository.findByUsername(username);

        if (found == null) {
            return false;
        }

        return found.getPassword()
                .equals(password);
    }

    public User findByUsername(String username) {
        return repository.findByUsername(username);
    }
}