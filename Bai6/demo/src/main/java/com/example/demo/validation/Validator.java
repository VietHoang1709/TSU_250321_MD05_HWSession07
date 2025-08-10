package com.example.demo.validation;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class PhoneNumberValidator implements ConstraintValidator<ValidPhoneNumber, String> {

    @Override
    public boolean isValid(String phoneNumber, ConstraintValidatorContext context) {
        if (phoneNumber == null) {
            return false; // không được null
        }
        return phoneNumber.matches("^0\\d{9}$");
        // ^0 -> bắt đầu bằng 0
        // \\d{9} -> tiếp theo là 9 chữ số (tổng cộng 10 số)
    }
}
