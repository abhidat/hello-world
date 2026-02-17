package com.abhijit.firstspringbootproject;

import com.abhijit.firstspringbootproject.entities.Student;
import com.abhijit.firstspringbootproject.repositories.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public DataLoader(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // create a couple of students to verify persistence
        Student s1 = Student.builder().firstName("John").lastName("Doe").email("john.doe@example.com").build();
        Student s2 = Student.builder().firstName("Jane").lastName("Smith").email("jane.smith@example.com").build();

        studentRepository.save(s1);
        studentRepository.save(s2);

        System.out.println("Saved students: " + studentRepository.findAll());
    }
}

