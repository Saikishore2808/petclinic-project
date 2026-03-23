package com.petclinic.petclinic;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        if (username.equals("admin") && password.equals("admin")) {
            return "dashboard";
        }

        return "login";
    }

    @GetMapping("/pets")
    public String pets() {
        return "pets";
        
    }
    @GetMapping("/addpet")
    public String addPet(){
    return "addpet";
    }
}