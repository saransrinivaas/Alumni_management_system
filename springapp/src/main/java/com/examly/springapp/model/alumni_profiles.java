package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "alumni_profiles")
public class alumni_profiles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", unique = true)
    private users user;

    private int graduationYear;
    private String industry;
    
    @Column(columnDefinition = "json")
    private String work_history;
    
    @Column(columnDefinition = "json")
    private String skills;

    private String bio;
    private Boolean is_mentor;


}