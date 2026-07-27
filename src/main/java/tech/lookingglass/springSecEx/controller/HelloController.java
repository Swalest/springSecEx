package tech.lookingglass.springSecEx.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/users")
    public String greet(HttpServletRequest request){
        return "Welcome to lookingglass techno: " + request.getSession().getId();
    }
}
