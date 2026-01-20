package com.example.standard_spring_task_1;

import jakarta.persistence.*;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE) // 확장성을 고려한 상속 구조
@DiscriminatorColumn(name = "dtype")
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long id;

    private String name;
    private int price;
    private int stockQuantity;

    @OneToMany(mappedBy = "items") // 카테고리 정책: 여러 카테고리에 속함
    private List<Category> categories = new ArrayList<>();
}