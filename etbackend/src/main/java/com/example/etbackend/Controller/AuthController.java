package com.example.etbackend.Controller;


import com.example.etbackend.Model.Users;
import com.example.etbackend.Repository.UserRepo;
import com.example.etbackend.Service.UserService;
import com.example.etbackend.configurations.SecurityConfig;
import com.example.etbackend.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    private final UserRepo repo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Users user) {
        Users exUser = repo.getByUsername(user.getUsername());
        if(exUser != null){
            return new ResponseEntity<>("User Already Exists" , HttpStatus.CONFLICT);
        }
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);

        return new ResponseEntity<>("SuccessFully Registered", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Users user) {
        String username = user.getUsername();
        String password = user.getPassword();

        var dbuser = repo.getByUsername(username);


        if(dbuser == null){
            return new ResponseEntity<>("User not Found" , HttpStatus.NOT_FOUND);
        }

        String dbPassword = dbuser.getPassword();

        if(!passwordEncoder.matches(password, dbPassword)){
            return new ResponseEntity<> ("Invalid Password" , HttpStatus.UNAUTHORIZED);
        }

        String token = jwtUtil.generateToken(user.getUsername());

        return ResponseEntity.ok(Map.of("token",token));
    }

}
