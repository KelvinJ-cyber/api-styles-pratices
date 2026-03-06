package com.project.apistylespratice;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class UserRESTController {

    private final UserService userService;
    public UserRESTController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/add-user")
    public Map<String, String> createUser(@RequestBody User user) {
        String role = "USER";
        userService.createUser(user.getName(), user.getEmail(), role);
        return Map.of("message", "User created successfully");
    }

    @GetMapping("/users")
    public Map<String, Object> getUsers() {
        return Map.of("users", userService.getUsers());
    }

    @DeleteMapping("/delete-user/{id}")
    public Map<String, String> deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return Map.of("message", "User deleted successfully");
    }

    @PutMapping("/update-user")
    public Map<String, String> updateUser(@RequestBody User user) {
        userService.updateUser(user.getId(), user.getName(), user.getEmail());
        return Map.of("message", "User updated successfully");
    }

}
