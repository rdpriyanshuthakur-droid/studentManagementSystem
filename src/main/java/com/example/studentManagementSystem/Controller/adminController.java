package com.example.studentManagementSystem.Controller;

import com.example.studentManagementSystem.DTO.facultyReqDTO;
import com.example.studentManagementSystem.DTO.facultyRespDTO;
import com.example.studentManagementSystem.DTO.studentReqDTO;
import com.example.studentManagementSystem.DTO.studentRespDTO;
import com.example.studentManagementSystem.Repository.studentRepository;
import com.example.studentManagementSystem.Service.facultyService;
import com.example.studentManagementSystem.Service.studentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
//@RequiredArgsConstructor
public class adminController {

    private final studentService studentService;

    private final facultyService facultyService;
    public adminController(studentService studentService,
                           facultyService facultyService) {
        this.studentService = studentService;
        this.facultyService = facultyService;
    }

//  <<<<<<<<<<<<-----------------------------------Students------------------------------------->>>>>>>>>>>>>>>>>>>>>>>>


    @GetMapping("/students")
    public ResponseEntity<List<studentRespDTO>> getAllStudents(){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }

    @PostMapping("/students")
    public ResponseEntity<studentRespDTO> addStudent(@RequestBody studentReqDTO studentReqDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(studentReqDTO));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<studentRespDTO> updateStudent(@PathVariable Long id,@RequestBody studentReqDTO studentReqDTO){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,studentReqDTO));
    }

    @PatchMapping("/students/{id}")
    public ResponseEntity<studentRespDTO> updateDetails(@RequestBody studentReqDTO studentReqDTO,@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudentDetails(studentReqDTO,id));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<studentRespDTO> searchByID(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.FOUND).body(studentService.searchByID(id));
    }

    @GetMapping("/students/byname")
    public ResponseEntity<List<studentRespDTO>> searchByName(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.FOUND).body(studentService.searchByName(name));
    }

    @GetMapping("/students/byemail")
    public ResponseEntity<studentRespDTO> searchByEmail(@RequestParam String email){
        return ResponseEntity.status(HttpStatus.FOUND).body(studentService.searchByEmail(email));
    }



//  <<<<<--------------------------------Faculty/Teachers----------------------------------------------------->>>>>>>>>>>>>>>>


    @GetMapping("/faculty")
    public ResponseEntity<List<facultyRespDTO>> getAllFaculty(){
        return ResponseEntity.status(HttpStatus.OK).body(facultyService.getAllFaculty());
    }

    @PostMapping("/faculty")
    public ResponseEntity<facultyRespDTO> addFaculty(@RequestBody facultyReqDTO facultyReqDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(facultyService.addFaculty(facultyReqDTO));
    }

    @PutMapping("/faculty/{id}")
    public ResponseEntity<facultyRespDTO> updateFaculty(@PathVariable Long id,@RequestBody facultyReqDTO facultyReqDTO){
        return ResponseEntity.status(HttpStatus.OK).body(facultyService.updateFaculty(id,facultyReqDTO));
    }
    @PatchMapping("/faculty/{id}")
    public ResponseEntity<facultyRespDTO> updateDetails(@RequestBody facultyReqDTO facultyReqDTO,@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(facultyService.updateFacultyDetails(facultyReqDTO,id));
    }
    @DeleteMapping("/faculty/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable Long id){
        facultyService.deleteFaculty(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/faculty/byname")
    public ResponseEntity<List<facultyRespDTO>> searchByFacultyName(@RequestParam String name){
        return ResponseEntity.status(HttpStatus.FOUND).body(facultyService.searchByName(name));
    }

    @GetMapping("/faculty/byemail")
    public ResponseEntity<facultyRespDTO> searchByFacultyEmail(@RequestParam String email){
        return ResponseEntity.status(HttpStatus.FOUND).body(facultyService.searchByEmail(email));
    }
    @GetMapping("/faculty/department")
    public ResponseEntity<List<facultyRespDTO>> searchByFacultyDepartment(@RequestParam String department){
        return ResponseEntity.status(HttpStatus.FOUND).body(facultyService.searchByDepartment(department));
    }
}
