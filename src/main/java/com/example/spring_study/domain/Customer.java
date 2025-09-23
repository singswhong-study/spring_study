package com.example.spring_study.domain;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Getter
@ToString
@NoArgsConstructor
@Table(name = "customer2")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Long regdate;

    public Customer(String name, Long regdate){
        this.name = name;
        this.regdate = regdate;
    }

}
