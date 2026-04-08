package com.Crud.Advanced.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
@Data                  // Lombok: getters + setters + toString + equals + hashCode
@NoArgsConstructor     // Lombok: no-arg constructor (JPA ko chahiye)
@AllArgsConstructor    // Lombok: all-arg constructor
@Builder               // Lombok: builder pattern
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String department;

    @Column(nullable = false)
    private Double salary;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist  // Save hone se pehle automatically time set ho jaata hai
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}