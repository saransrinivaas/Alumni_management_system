package com.examly.springapp.model;

// import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;

// import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "users")
public class users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password_hash;
    private String first_name;
    private String last_name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserType user_type;

    private String profile_picture_url;
    private Boolean is_verified;
    private Boolean is_active;

    public enum UserType {
        STUDENT,
        ALUMNUS
    }
}
