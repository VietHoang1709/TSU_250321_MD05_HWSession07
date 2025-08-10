package com.example.demo.model;

import com.example.validation.ValidPhoneNumber;
import javax.validation.constraints.NotBlank;

public class UserForm {

    @NotBlank(message = "Tên không được để trống")
    private String name;

    @ValidPhoneNumber
    private String phoneNumber;

    // getter & setter
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
