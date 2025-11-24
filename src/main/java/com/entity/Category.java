package com.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categories2")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "userid")  // Tạo khóa ngoại tới User.id
    private User user;

    @Override
    public String toString() {
        return "Category{id=" + id + ", name=" + name + "}";
    }
    // Các cột khác nếu cần
}

//public class Category {
//
//    @Id
//    @Column(columnDefinition = "NVARCHAR(100)", nullable = false)
//    private String name;
//
//    @Id
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;
//}
