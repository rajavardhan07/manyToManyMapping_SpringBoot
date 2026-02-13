package com.hartford.example.MTM.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "projects")
public class Project {
    @Id
    private Long id;
    private String name;
    @JsonIgnore
    @ManyToMany(mappedBy = "projects" )
    private java.util.Set<Employee> employees = new java.util.HashSet<>();
}
