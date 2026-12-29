package com.example.etbackend.Service;

import com.example.etbackend.JwtFilter;
import com.example.etbackend.Model.UserPrincipal;
import com.example.etbackend.Model.Users;
import com.example.etbackend.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class MyUserDetailService implements UserDetailsService {

    private static final Logger log = LoggerFactory.getLogger(JwtFilter.class);

    @Autowired
    UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = repo.getByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException("User not found!");
        }

        log.info("RAW_DB_ROLE username={} role=[{}]", username, user.getRole());
        log.info("EXPECTED_AUTHORITY= [ROLE_{}]" , user.getRole());

        return new UserPrincipal(user);
    }
}
