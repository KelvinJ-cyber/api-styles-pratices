package com.project.apistylespratice;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserGraphQLController {

    private UserService userService;
    public UserGraphQLController(UserService userService) {
        this.userService = userService;
    }

    @QueryMapping(name = "users")
    public List<User> getUsers() {
        return  userService.getUsers();

    }

    @QueryMapping(name = "user")
    public User getUserById( @Argument int id) {
        System.out.println("Searching user: " + id);
        return userService.getById(id);
    }

    @MutationMapping
    public User createUser(@Argument String name, @Argument String email) {
        String role = "USER";
        return userService.createUser(name, email, role);
    }

    @MutationMapping
     public User deleteUser( @Argument int id){
        return userService.deleteUser(id);
    }

    @MutationMapping
    public User updateUser(@Argument int id, @Argument String name, @Argument String email){
        return userService.updateUser(id, name, email);
    }
}
