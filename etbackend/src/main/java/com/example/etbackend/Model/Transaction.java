package com.example.etbackend.Model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@Entity
public class Transaction {
    @Id
    private int id;

    private String type;
    private BigInteger amount;
    private String category;
    private LocalDate date;
    private String paymentMethod;
    private String description;

    @Column(length = 1000)
    private String notes;
}
