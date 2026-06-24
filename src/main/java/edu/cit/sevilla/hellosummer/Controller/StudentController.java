package edu.cit.sevilla.hellosummer.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/students")
public class StudentController {
    @GetMapping
    public String showStudentRegister(){
        return "studentRegister";
    }

    @GetMapping("/new")
    public String showStudentNewAccountPage(){
        return "studentNewAccount";
    }

    @PostMapping
    public String postStudentRecord(){
        return "studentRecord";
    }
}
