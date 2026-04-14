package com.coderaptor.taskapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.NotFound;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotBlank(message = "title must not be blank")
    private String title;

    private boolean done;

    public Task() {}

    public Task (String title, boolean done){
        this.title = title;
        this.done = done;
    };

    public Long getId() { return id; }

    public String getTitle(){
        return title;
    }

    public boolean isDone() {
        return done;
    }

    public void setTitle(String title){this.title = title; }

    public void setDone(boolean done){
        this.done = done;
    }
}
