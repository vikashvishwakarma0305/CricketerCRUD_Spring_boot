package com.example.cricketerCRUD.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BCCIEntity {

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Id
    private String name;
    private String email;
    private String password;

    public String getRoll() {
        return roll;
    }

    public void setRoll(String roll) {
        this.roll = roll;
    }

    private String roll;
}
