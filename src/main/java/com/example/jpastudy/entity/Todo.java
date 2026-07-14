package com.example.jpastudy.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Column(nullable = false)
    private String title;

    @Setter
    private boolean done;

    protected Todo() {
    }

    public Todo(String title) {
        this.title = title;
        this.done = false;
    }
}
