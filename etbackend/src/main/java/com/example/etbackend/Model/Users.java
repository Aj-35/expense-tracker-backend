package com.example.etbackend.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;


@Data
@Entity
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String username;
    private String password;

    private String role = "USER";

    @PrePersist
    protected void onCreate(){
        if(this.role == null){
            this.role = "USER";
        }
    }

}
