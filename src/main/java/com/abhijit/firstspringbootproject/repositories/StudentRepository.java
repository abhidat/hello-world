package com.abhijit.firstspringbootproject.repositories;

import com.abhijit.firstspringbootproject.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}

