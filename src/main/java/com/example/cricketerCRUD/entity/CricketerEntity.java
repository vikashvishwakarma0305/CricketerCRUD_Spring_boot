package com.example.cricketerCRUD.entity;

import jakarta.persistence.*;

@Entity
public class CricketerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Important!
    private Long cricket_id;
    private String cricketer_name;
    private String email;
    private String country;
    private String specialization;
    private String password;
    private String roll;

    public String getRoll() {
        return roll;
    }

    public void setRoll(String roll) {
        this.roll = roll;
    }

    public Long getCricket_id() {
        return cricket_id;
    }

    public void setCricket_id(Long cricket_id) {
        this.cricket_id = cricket_id;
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
    public String getCricketer_name() {
        return cricketer_name;
    }

    public void setCricketer_name(String cricketer_name) {
        this.cricketer_name = cricketer_name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
