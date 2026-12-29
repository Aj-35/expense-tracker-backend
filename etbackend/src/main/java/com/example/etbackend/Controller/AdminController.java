package com.example.etbackend.Controller;


import com.example.etbackend.Model.Users;
import com.example.etbackend.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AdminController {


    @GetMapping("/admin/")
    public String adminonly(){
        return "Admin only Page";
    }

    @GetMapping("/user/")
    public String useronly(){
        return "User only Page";
    }

    @GetMapping("/")
    public String welcome(){
        return "Welcome Page";
    }

}
