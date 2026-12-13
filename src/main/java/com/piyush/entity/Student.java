package com.piyush.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import lombok.Data;
import lombok.ToString;

@Entity
@Data
@Table(name = "Students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private Long id;

    @Column(name = "Student_ID", nullable = false, unique = true)
    private String studentId;

    @Column(name = "Student_Name", nullable = false)
    private String name;

    @Column(name = "Student_Email", unique = true, nullable = false)
    private String email;

    @Column(name = "Phone_Number", nullable = false)
    private String phone;

    @Column(name = "Department", nullable = false)
    private String department;

    @Column(name = "Year", nullable = false)
    private Integer year;

    @Column(name = "CreatedAt", nullable = false)
    private LocalDateTime createdAt;
    
    @OneToMany(mappedBy = "reportedBy")
    @ToString.Exclude
    private List<Item> reportedItems;
    
    @OneToMany(mappedBy = "claimant")
    @ToString.Exclude
    private List<Claim> submittedClaim;
    
    @PrePersist
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }
}