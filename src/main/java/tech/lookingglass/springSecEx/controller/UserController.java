package tech.lookingglass.springSecEx.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.lookingglass.springSecEx.model.User;
import tech.lookingglass.springSecEx.services.UserService;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody() User user){
        return this.userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody() User user){
        return this.userService.verify(user);
    }
}
