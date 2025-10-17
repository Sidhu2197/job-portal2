package com.example.SpringJDBC.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "job_posts")
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int postId;

    @NotNull(message = "Profile cannot be null")
    @Size(min = 3, message = "Profile name must be at least 3 characters")
    private String postProfile;

    @NotNull(message = "Description cannot be null")
    @Size(min = 10, message = "Description must be at least 10 characters")
    private String postDesc;

    @NotNull(message = "Experience cannot be null")
    private Integer reqExperience;

    @NotNull(message = "Tech stack cannot be null")
    @Size(min = 1, message = "Tech stack cannot be empty")
    private String postTechStack;
}