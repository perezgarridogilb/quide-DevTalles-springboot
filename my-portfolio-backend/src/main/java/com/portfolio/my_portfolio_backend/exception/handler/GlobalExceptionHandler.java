package com.portfolio.my_portfolio_backend.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.portfolio.my_portfolio_backend.exception.ValidationException;

@ControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(ValidationException.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
public String handleValidationException(ValidationException ex, Model model){

    model.addAttribute("errors", ex.getBindingResult().getAllErrors());
    model.addAttribute("message", "Se encontraron errores de validación");

    return "error/validation";
}
}
