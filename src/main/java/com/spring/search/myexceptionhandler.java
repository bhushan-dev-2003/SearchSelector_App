package com.spring.search;

//this exception method  handle all the controller 

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice//this anotation handle excepetion all the controller
public class myexceptionhandler {

	
      @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(NullPointerException.class)
    public String handleNullPointer(Model m) {
        System.out.println("Null pointer exception occurred");
        m.addAttribute("msg", "Null pointer exception occurred");
        return "error_page";
    }

    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(NumberFormatException.class)
    public String handleNumberFormat(Model m) {
        System.out.println("Number format exception occurred");
        m.addAttribute("msg", "Number format exception occurred");
        return "error_page";
    }

    @ResponseStatus(value=HttpStatus.BAD_REQUEST)
    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model m) {
        System.out.println("Generic exception occurred");
        m.addAttribute("msg", "Generic exception occurred: " + e.getMessage());
        return "error_page";
    }
}
