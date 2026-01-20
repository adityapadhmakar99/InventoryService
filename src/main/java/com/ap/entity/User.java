package com.ap.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
public class User {
    private UUID id;
    private String name;

    public User(String name){
        this.id = UUID.randomUUID();
        this.name = name;
    }
}
