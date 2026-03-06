package com.spring.search;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Controller
public class exception {

    @RequestMapping("/home/{idd}/{username}")
    public String handle(@PathVariable("idd") int id, @PathVariable("username") String name) {
        System.out.println(id);
        System.out.println(name);
        Integer.parseInt("name");  // This will throw NumberFormatException
        return "Home";
    }

    @RequestMapping("/home")
    public String home() {
        System.out.println("Hello");
        String str = null;
        System.out.println(str.length());  // This will throw NullPointerException
        return "Home";
    }
////this exception method  handle with only this controller but 
//    //exception handle all the controlller then different type use 
//    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
//    @ExceptionHandler(NullPointerException.class)
//    public String handleNullPointer(Model m) {
//        System.out.println("Null pointer exception occurred");
//        m.addAttribute("msg", "Null pointer exception occurred");
//        return "error_page";
//    }
//
//    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
//    @ExceptionHandler(NumberFormatException.class)
//    public String handleNumberFormat(Model m) {
//        System.out.println("Number format exception occurred");
//        m.addAttribute("msg", "Number format exception occurred");
//        return "error_page";
//    }
//
//    @ResponseStatus(value=HttpStatus.BAD_REQUEST)
//    @ExceptionHandler(Exception.class)
//    public String handleGenericException(Exception e, Model m) {
//        System.out.println("Generic exception occurred");
//        m.addAttribute("msg", "Generic exception occurred: " + e.getMessage());
//        return "error_page";
//    }
}
