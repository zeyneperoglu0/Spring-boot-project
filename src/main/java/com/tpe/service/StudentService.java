package com.tpe.service;

import com.tpe.domain.Student;
import com.tpe.dto.StudentDTO;
import com.tpe.exception.ConflictException;
import com.tpe.exception.ResourceNotFoundException;
import com.tpe.mapper.StudentMapper;
import com.tpe.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAll() {
        return studentRepository.findAll();

    }

    public void createStudent(Student student) {

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new ConflictException("Email is already exist : " + student.getEmail());

        }
        studentRepository.save(student);

    }


    public Student findStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Student not found by id : " + id));


    }


    public void deleteStudent(Long id) {
        Student student = findStudent(id);

        studentRepository.deleteById(id);

    }


    public void updateStudent(Long id, StudentDTO studentDTO) {
        Student student = findStudent(id);

        boolean emailExist = studentRepository.existsByEmail(studentDTO.getEmail());
        if (emailExist && !studentDTO.getEmail().equals(student.getEmail())) {
            throw new ConflictException("Email is already exist");
        }

        if (studentDTO.getFirstName() != null) {
            student.setFirstName(studentDTO.getFirstName());
        }
        if (studentDTO.getLastName() != null) {
            student.setLastName(studentDTO.getLastName());
        }
        if (studentDTO.getGrade() != null) {
            student.setGrade(studentDTO.getGrade());
        }
        if (studentDTO.getEmail() != null) {
            student.setEmail(studentDTO.getEmail());
        }
        if (studentDTO.getPhoneNumber() != null) {
            student.setPhoneNumber(studentDTO.getPhoneNumber());
        }

        studentRepository.save(student);

    }

    public Page<Student> getAllWithPage(Pageable pageable) {


        return null;
    }



    public  List<Student> findStudent(String lastName){
       return studentRepository.findByLastName(lastName);

    }





    private final StudentMapper studentMapper;

    public  StudentDTO getStudent(Long id){

        Student student = studentRepository.findById(id).orElseThrow();
        return studentMapper.toDTO(student);
    }


public List<Student> findAllByGrade(Integer grade){
      return   studentRepository.findAllEqualsByGrade(grade);
}


public StudentDTO findStudentDTOById(Long id){
     return studentRepository.findStudentDTOById(id).orElseThrow(()->
             new ResourceNotFoundException("Student not found with id : " + id ));

}


}
