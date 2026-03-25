package com.Dapp.medical_service_app.service;

import com.Dapp.medical_service_app.model.User;
import com.Dapp.medical_service_app.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class UserService {
    private  UserRepository repo;
    @Autowired
    public UserService(UserRepository repo){
        this.repo=repo;
    }


    public User addUser(User user) {
       return  repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User getUserByID(int id) {
       return repo.findById(id).orElseThrow(()->new RuntimeException("User not found with that id"));
    }

    public User deleteUser(int id){
        User user=repo.findById(id).orElseThrow(()->new RuntimeException("user not found with that id"));
         repo.deleteById(id);
         return user;
    }

    public User updateUser(int id, User updatedUser) {
        User user = repo.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(updatedUser.getPassword());
        user.setRole(updatedUser.getRole());
        return repo.save(user);
    }

    public User getUserName(String name){
        return repo.findByName(name);
    }

    public User getUserByEmail(String email) {
        // Implement logic to fetch user by email from the database
        return repo.findByEmail(email);
    }

}
