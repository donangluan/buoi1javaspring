package com.example.buoi1javaspring.service;

import com.example.buoi1javaspring.entity.Users;
import com.example.buoi1javaspring.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

    @Autowired
    private UsersRepository usersRepository;

    public Users login(String username, String password) {
        Users user = usersRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public void register(String username, String password, String role) {
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        usersRepository.save(user);

    }

    public boolean existsByUsername(String username) {
        return usersRepository.findByUsername(username) != null;
    }
}
