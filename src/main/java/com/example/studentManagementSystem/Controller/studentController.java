package com.example.studentManagementSystem.Controller;


import com.example.studentManagementSystem.DTO.studentRespDTO;
import com.example.studentManagementSystem.Repository.studentRepository;
import com.example.studentManagementSystem.Service.studentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
//@RequiredArgsConstructor
public class studentController {


    private final studentService studentService;
    public studentController(studentService studentService) {
        this.studentService = studentService;
    }


    @GetMapping("/profile/{id}")
    public ResponseEntity<studentRespDTO> searchByID(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.FOUND).body(studentService.searchByID(id));
    }

    @GetMapping("/profile/byname")
    public ResponseEntity<List<studentRespDTO>> searchByName(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.FOUND).body(studentService.searchByName(name));
    }

    @GetMapping("/profile/byemail")
    public ResponseEntity<studentRespDTO> searchByEmail(@RequestParam String email){
        return ResponseEntity.status(HttpStatus.FOUND).body(studentService.searchByEmail(email));
    }

}
