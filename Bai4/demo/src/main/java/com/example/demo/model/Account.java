package com.example.demo.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Account {
    @NotNull(message = "Khong duoc null")
    @NotBlank(message = "Khong duoc de trong")
    String UserName;
    @NotNull(message = "Khong duoc null")
    @Email(message = "Email khong dung dinh dang")
    String UserEmail;
    @NotNull(message = "Khong duoc null")
    @Size(min = 8,message = "password co it nhat 8 ky tu")
    String UserPassword;

    public Account() {
    }

    public Account(String userName, String userEmail, String userPassword) {
        UserName = userName;
        UserEmail = userEmail;
        UserPassword = userPassword;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }

    public String getUserEmail() {
        return UserEmail;
    }

    public void setUserEmail(String userEmail) {
        UserEmail = userEmail;
    }

    public String getUserPassword() {
        return UserPassword;
    }

    public void setUserPassword(String userPassword) {
        UserPassword = userPassword;
    }
}
