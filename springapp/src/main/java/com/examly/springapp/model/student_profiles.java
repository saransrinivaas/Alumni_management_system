package com.examly.springapp.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "student_profiles")
public class student_profiles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", unique = true)
    private users user;

    private int expected_graduation_year;

    @Column(columnDefinition = "json")
    private String academic_intrests;

    private String carrer_goals;

    @Column(columnDefinition = "json")
    private String skills;

    private String bio;
    
    private Boolean is_mentee;
}
