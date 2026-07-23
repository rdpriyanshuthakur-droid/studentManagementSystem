package com.example.studentManagementSystem.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class facultyRespDTO {
    private Long id;
    private String name;
    private String email;
    private String department;
}
