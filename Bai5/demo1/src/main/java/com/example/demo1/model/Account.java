package com.example.demo1.model;

import com.example.demo1.validation.ValidEmail;
import jakarta.validation.constraints.NotBlank;

public class Account {
    @NotBlank(message = "Ten khong duoc de trong")
    String name;
    String password;
    @ValidEmail(message = "Khong dung dinh dang Email")
    String email;
    public Account() {
    }

    public Account(String name, String password, String email) {
        this.name = name;
        this.password = password;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
