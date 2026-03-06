package com.project.apistylespratice;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final  UserRepo userRepo;
    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public List<User> getUsers() {
        return userRepo.findAll();
    }

    public User getById(int id){
       return
               userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
    }

    public User createUser(String name, String email, String role) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setRole(role);
        return userRepo.save(user);
    }

    public User deleteUser(int id) {
        User user = userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        userRepo.delete(user);
        return user;
    }

    public User updateUser(int id, String name, String email){
        User user = userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        user.setName(name);
        user.setEmail(email);
        return userRepo.save(user);
    }



}
