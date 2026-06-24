package edu.cit.sevilla.hellosummer.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentController {
    @GetMapping
    public String showStudentRegister(){
        return "";
    }

    @GetMapping
    public String showStudentNewAccountPage(){
        return "";
    }

    @GetMapping
    public String postStudentRecord(){
        return "";
    }
}
