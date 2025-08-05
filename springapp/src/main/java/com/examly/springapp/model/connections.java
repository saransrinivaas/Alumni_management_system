package com.examly.springapp.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
// import jakarta.persistence.Column;
import lombok.Data;
import jakarta.persistence.EnumType;

@Entity
@Data
@Table(name = "connections")
public class connections {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    @JoinColumn(name = "receiver_id", referencedColumnName = "id", unique = true)
    private users receiver;
    
    @OneToOne
    @JoinColumn(name = "sender_id", referencedColumnName = "id", unique = true)
    private users sender;

    @Enumerated(EnumType.STRING)
    private Status status;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime created_at;


    public enum Status {
        PENDING,
        ACCEPTED,
        REJECTED
    }

}