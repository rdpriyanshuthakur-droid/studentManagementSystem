package com.example.studentManagementSystem.Repository;

import com.example.studentManagementSystem.Entity.faculty;
import com.example.studentManagementSystem.Entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface facultyRepository extends JpaRepository<faculty,Long> {

    List<faculty> findByNameContainingIgnoreCase(String name);

    Optional<faculty> findByEmail(String email);

    List<faculty> findByDepartmentContainingIgnoreCase(String department);
}
