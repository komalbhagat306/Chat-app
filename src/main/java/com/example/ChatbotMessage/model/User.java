package com.example.ChatbotMessage.model;

import jakarta.persistence.*;

@Entity
@Table(name="/user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private String password;
}
