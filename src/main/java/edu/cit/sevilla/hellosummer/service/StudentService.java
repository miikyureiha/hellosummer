package edu.cit.sevilla.hellosummer.service;

import edu.cit.sevilla.hellosummer.entities.Student;
import edu.cit.sevilla.hellosummer.repository.StudentRepository;
import edu.cit.sevilla.hellosummer.entities.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student){
        if(studentRepository.existsById(student.getId())){
            throw new IllegalArgumentException("User already exists.");
        }

        Student newStudent = new Student();
        newStudent.setFirstName(student.getFirstName());
        newStudent.setLastName(student.getLastName());
        newStudent.setMiddleName(student.getMiddleName());
        newStudent.setPassword(student.getPassword());

        return studentRepository.save(student);
    }
}
