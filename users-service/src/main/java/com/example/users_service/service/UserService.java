
package com.example.users_service.service;


import com.example.users_service.model.User;
import com.example.users_service.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

	@Autowired
    private UserRepository repository;

   
    
    public User createUser(User user) {
        return repository.save(user);
    }

    
    public List<User> getAllUsers() {
        return repository.findAll();
    }

   
    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }

    public Optional<User> updateUser(Long id, User userDetails) {
        return repository.findById(id).map(user -> {
            user.setName(userDetails.getName());
            user.setEmail(userDetails.getEmail());
            return repository.save(user);
        });
    }

    
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
