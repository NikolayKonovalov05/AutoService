package com.example.untitled.validator;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CustomValidatorMobileNumber implements ConstraintValidator<AnnotMobileNumber,String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        char [] chars = value.toCharArray();

        if (value == null || value.isBlank()) {

        }

        if(value.startsWith("+375") || value.startsWith("80")) {

        }

        if(value.length() == 11) {

            for(char character: chars) {
                if(!Character.isDigit(character))
                    return false;
            } return true;
        }

        if (value.startsWith("+") && value.length()==13) {

            String newString = value.substring(1,value.length()-1);
            char [] newChars = newString.toCharArray();
            for(char character: newChars) {
                if(!Character.isDigit(character))
                    return false;
            } return true;
        }
        return false;
    }

    @Override
    public void initialize(AnnotMobileNumber constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }
}
