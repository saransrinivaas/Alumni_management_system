package com.examly.springapp.model;

import jakarta.persistence.GeneratedValue;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "password_reset_tokens")  
public class password_reset_tokens {
    
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    private String token;

    @OneToOne 
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private users user;

    @Column(name = "expiry_date", nullable = false)
    private LocalDateTime expiryDate;

}
