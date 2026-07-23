package com.example.studentManagementSystem.Service;

import com.example.studentManagementSystem.DTO.facultyReqDTO;
import com.example.studentManagementSystem.DTO.facultyRespDTO;
import com.example.studentManagementSystem.Entity.Gender;
import com.example.studentManagementSystem.Entity.faculty;
import com.example.studentManagementSystem.Repository.facultyRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class facultyService {

    private  final facultyRepository facultyRepository;
    private final ModelMapper modelMapper;

    public List<facultyRespDTO> getAllFaculty() {
        List<faculty> facultyList= facultyRepository.findAll();
        return facultyList.stream().map(faculty -> modelMapper.map(faculty, facultyRespDTO.class)).collect(Collectors.toList());
    }

    public facultyRespDTO addFaculty(facultyReqDTO facultyReqDTO) {
        faculty faculty=modelMapper.map(facultyReqDTO,faculty.class);
        faculty Faculty=facultyRepository.save(faculty);
        return  modelMapper.map(Faculty,facultyRespDTO.class);
    }


    public facultyRespDTO updateFaculty(Long id, facultyReqDTO facultyReqDTO) {

        faculty existingFaculty=facultyRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Faculty not Found!!!!!!"));
        modelMapper.map(facultyReqDTO,existingFaculty);
        facultyRepository.save(existingFaculty);
        return modelMapper.map(existingFaculty, facultyRespDTO.class);

    }

    public facultyRespDTO updateFacultyDetails(facultyReqDTO facultyReqDTO, Long id) {
        faculty existingFaculty=facultyRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Faculty not Found!!!!!!"));
        if(facultyReqDTO.getName() !=null){
            existingFaculty.setName(facultyReqDTO.getName());
        }
        if(facultyReqDTO.getEmail() !=null){
            existingFaculty.setEmail(facultyReqDTO.getEmail());
        }
        if(facultyReqDTO.getDepartment() !=null){
            existingFaculty.setDepartment(facultyReqDTO.getDepartment());
        }
        if(facultyReqDTO.getDob() !=null){
            existingFaculty.setDob(facultyReqDTO.getDob());
        }
        if(facultyReqDTO.getGender() !=null){
            existingFaculty.setGender(Gender.valueOf(facultyReqDTO.getGender()));
        }
        if(facultyReqDTO.getCity() !=null){
            existingFaculty.setCity(facultyReqDTO.getCity());
        }
        if(facultyReqDTO.getState() !=null){
            existingFaculty.setState(facultyReqDTO.getState());
        }
        faculty updatedFaculty=facultyRepository.save(existingFaculty);
        return new facultyRespDTO(updatedFaculty.getId(), updatedFaculty.getName(), updatedFaculty.getEmail(), updatedFaculty.getDepartment());
    }


    public void deleteFaculty(Long id) {
        faculty existingFaculty=facultyRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Faculty not Found!!!!!!"));
        facultyRepository.deleteById(id);
    }

    public List<facultyRespDTO> searchByName(String name) {
        List<faculty> facultyByName=facultyRepository.findByNameContainingIgnoreCase(name);
        return facultyByName.stream().map(faculty -> modelMapper.map(faculty, facultyRespDTO.class)).toList();
    }

    public facultyRespDTO searchByEmail(String email) {
        faculty existingFaculty=facultyRepository.findByEmail(email).orElseThrow(()->new EntityNotFoundException("Faculty not Found!!!!!!"));
        return modelMapper.map(existingFaculty,facultyRespDTO.class);
    }

    public List<facultyRespDTO> searchByDepartment(String department) {
        List<faculty> facultyByDepartment=facultyRepository.findByDepartmentContainingIgnoreCase(department);
        return facultyByDepartment.stream().map(faculty -> modelMapper.map(faculty, facultyRespDTO.class)).toList();
    }
}
