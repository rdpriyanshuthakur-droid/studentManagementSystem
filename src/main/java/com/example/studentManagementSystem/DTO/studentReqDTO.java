package com.example.studentManagementSystem.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class studentReqDTO {
    private String name;
    private String email;
    private LocalDate dob;
    private String gender;
    private String city;
    private String state;
}
