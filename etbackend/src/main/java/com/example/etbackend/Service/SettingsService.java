package com.example.etbackend.Service;

import com.example.etbackend.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SettingsService {

    @Autowired
    UserRepo userRepo;

    public void getSettings() {
        userRepo.findAll();
    }


    public void putSettings(int id) {
        userRepo.findById(id);
    }
}
