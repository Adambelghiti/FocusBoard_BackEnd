package com.example.focusboard.entities;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String title;
    public String description;
    public String status;

    public void setId(long id) {
        this.id = id;
    }

    public Task(String title, String description, String status) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.id = id;
    }
    public Task(){}
}
