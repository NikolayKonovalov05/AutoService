package com.example.untitled.validator;


import com.example.untitled.exception.custom.IncorrectBLRMobileNumberException;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CustomValidatorMobileNumber implements ConstraintValidator<BLRMobileNumber, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) throws IncorrectBLRMobileNumberException {
        char[] chars = value.toCharArray();

        if (value.length() == 11 && value.startsWith("80")) {

            for (char character : chars) {
                if (!(Character.isDigit(character))) {
                    return true;
                }
            }
            return true;
        }

        if (value.startsWith("+375") && value.length() == 13) {

            String newString = value.substring(1, value.length() - 1);
            char[] newChars = newString.toCharArray();
            for (char character : newChars) {
                if (!(Character.isDigit(character))) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }
}
