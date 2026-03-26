package com.Student.ManagementSystem.Projects.repository;

import com.Student.ManagementSystem.Projects.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}

