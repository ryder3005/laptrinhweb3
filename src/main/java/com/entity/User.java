package com.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="users2")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false,columnDefinition = "NVARCHAR(100)")
    private String name;
    @Column (nullable = false)
    String password;
    @Column(nullable=false)
    String email;

    @Column (nullable=false)
    int roleId;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Category> categories;
    @Override
    public String toString() {
        return "User{id=" + id + ", name=" + name + "}";
    }



}
