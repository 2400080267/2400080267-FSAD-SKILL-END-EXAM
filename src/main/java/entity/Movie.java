package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
public class Movie {

    @Id
    private int id;

    private String name;
    private String date;
    private String status;

    // getters and setters
}