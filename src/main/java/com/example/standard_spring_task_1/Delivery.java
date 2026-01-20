package com.example.standard_spring_task_1;

import jakarta.persistence.*;
import jakarta.persistence.Id;

@Entity
public class Delivery {
    @Id @GeneratedValue
    @Column(name = "delivery_id")
    private Long id;

    private String city;
    private String street;
    private String zipcode;

    @OneToOne(mappedBy = "delivery", fetch = FetchType.LAZY)
    private Order order;
}