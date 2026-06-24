package edu.cit.sevilla.hellosummer.repository;

import edu.cit.sevilla.hellosummer.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    //boolean existsById(Long id);
    Student findByFirstName(String firstName);
    //Optional<UserEntity> findById(Long id);
    Optional<Student> findByLastName(String lastName);
    Optional<Student> findByLastNameOrFirstName(String lastName, String firstName);
    //change to list to be able to use sortbyasc
}
