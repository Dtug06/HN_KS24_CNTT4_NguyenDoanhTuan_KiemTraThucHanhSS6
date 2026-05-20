package org.example.btthdaugio.repository;

import org.example.btthdaugio.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}