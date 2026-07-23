package com.example.studentManagementSystem.Repository;

import com.example.studentManagementSystem.Entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface studentRepository extends JpaRepository<student,Long> {
    List<student> findByNameContainingIgnoreCase(String name);

    Optional<student> findByEmail(String email);


}
