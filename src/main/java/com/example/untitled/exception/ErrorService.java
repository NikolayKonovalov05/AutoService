package com.example.untitled.exception;

import com.example.untitled.exception.custom.UserNotFoundException;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDateTime;

@Service
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ErrorService {

    private ErrorDto errorDto = new ErrorDto();

    public ErrorDto totalError(Exception exception) {

        errorDto.setType(exception.getClass().getSimpleName());
        errorDto.setMessage(exception.getMessage());
        errorDto.setLocalDateTime(LocalDateTime.now());
        errorDto.setCode(500);
        return errorDto;
    }

    public ErrorDto userError(UserNotFoundException userNotFoundException) {

        errorDto.setType("UserNotFoundException");
        errorDto.setMessage(userNotFoundException.getMessage());
        errorDto.setLocalDateTime(LocalDateTime.now());
        errorDto.setCode(404);
        return errorDto;
    }

    public ErrorDto methodArgumentNotValid(MethodArgumentNotValidException exception) {

        errorDto.setType("MethodArgumentNotValidException");
        errorDto.setMessage(exception.getMessage());
        errorDto.setLocalDateTime(LocalDateTime.now());
        errorDto.setCode(400);
        return errorDto;
    }
}
