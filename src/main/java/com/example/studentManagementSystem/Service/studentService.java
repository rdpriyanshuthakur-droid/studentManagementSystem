package com.example.studentManagementSystem.Service;

import com.example.studentManagementSystem.DTO.studentReqDTO;
import com.example.studentManagementSystem.DTO.studentRespDTO;
import com.example.studentManagementSystem.Entity.Gender;
import com.example.studentManagementSystem.Entity.student;
import com.example.studentManagementSystem.Repository.studentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class studentService {
    private  final studentRepository studentRepository;
    private final ModelMapper modelMapper;


    public List<studentRespDTO> getAllStudents() {
        List<student> studentList=studentRepository.findAll();
        return studentList.stream().map(student -> modelMapper.map(student, studentRespDTO.class)).collect(Collectors.toList());

    }

    public studentRespDTO addStudent(studentReqDTO studentReqDTO) {
        student Student=modelMapper.map(studentReqDTO,student.class);
        student student=studentRepository.save(Student);
        return modelMapper.map(student, studentRespDTO.class);
    }


    public studentRespDTO updateStudentDetails(studentReqDTO studentReqDTO, Long id) {
        student existingStudent=studentRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Student not found!!!!!!"));
        if(studentReqDTO.getName() != null){
            existingStudent.setName(studentReqDTO.getName());
        }
        if(studentReqDTO.getEmail() !=null){
            existingStudent.setEmail(studentReqDTO.getEmail());
        }
        if(studentReqDTO.getCity() !=null){
            existingStudent.setCity(studentReqDTO.getCity());
        }
        if(studentReqDTO.getDob() !=null){
            existingStudent.setDob(studentReqDTO.getDob());
        }
        if(studentReqDTO.getState() !=null){
            existingStudent.setState(studentReqDTO.getState());
        }
        if(studentReqDTO.getGender() !=null){
            existingStudent.setGender(Gender.valueOf(studentReqDTO.getGender()));
        }
        student updatedStudent=studentRepository.save(existingStudent);
        return new studentRespDTO(updatedStudent.getId(),
                updatedStudent.getName(),
                updatedStudent.getEmail()
        );
    }

    public studentRespDTO updateStudent(Long id, studentReqDTO studentReqDTO) {
        student existingStudent=studentRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Student not found !!!!"));
        modelMapper.map(studentReqDTO,existingStudent);
        studentRepository.save(existingStudent);
        return modelMapper.map(existingStudent, studentRespDTO.class);
    }

    public void deleteStudent(Long id) {
        if(!studentRepository.existsById(id)) {
            throw new EntityNotFoundException("Student not found!!");
        }
        studentRepository.deleteById(id);
    }

    public studentRespDTO searchByID(Long id) {
        student existingStudent=studentRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Student not found!!!!!"));
        return modelMapper.map(existingStudent, studentRespDTO.class);
    }

    public List<studentRespDTO> searchByName(String name) {
        List<student> studentsByName=studentRepository.findByNameContainingIgnoreCase(name);
        return studentsByName.stream().map(student-> modelMapper.map(student, studentRespDTO.class)).toList();
    }

    public studentRespDTO searchByEmail(String email) {
        student existingStudent=studentRepository.findByEmail(email).orElseThrow(()-> new EntityNotFoundException("Student not Found!!!!!!!!!!!!"));
        return modelMapper.map(existingStudent, studentRespDTO.class);
    }
}
