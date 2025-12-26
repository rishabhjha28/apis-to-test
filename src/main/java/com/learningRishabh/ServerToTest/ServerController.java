package com.learningRishabh.ServerToTest;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServerController {

    @GetMapping("/useremail/{id}")
    public String getUserEmail(@PathVariable int id) {
        System.out.println(id);
        return "user" + id + "@example.com";
    }

    @GetMapping("/username/{id}")
    public String getUserName(@PathVariable int id) {
        return "User" + id;
    }

    @GetMapping("/userdetails")
    public String getUserDetails(
            @RequestParam String email,
            @RequestParam String name
    ) {
        return "Details of User name " + name + " with email " + email;
    }


}
