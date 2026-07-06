package expensy.backendProgram.controllers;

import expensy.backendProgram.models.User;
import expensy.backendProgram.models.UserLogin;
import expensy.backendProgram.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/registerUser")
    public Object registerUser(@RequestBody User user){
        return userService.registerUser(user);
    }

    @PostMapping("/loginUser")
    public Object loginUser(@RequestBody UserLogin userLogin){
        return userService.loginUser(userLogin.getEmail(),userLogin.getPassword());
    }

    @GetMapping("/getUser")
    public Object getUser(@RequestHeader("token") String token){
        return userService.getUser(token);
    }

}
