package com.tpe.repository;

import com.tpe.domain.Student;
import com.tpe.dto.StudentDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

 //mailleri unıquelık kontrolu

    boolean existsByEmail(String email);//türetilmiş

    //veriyi getir(select)
    //findBy,readBy,getBy,queryBy,searchBy,streamBy,readByemail
    //findStudentByEmail
    //find ile By arasna yazdığınız kelimlerei Spring görmezdn gelir

    List<Student> findByLastName(String lastName);


@Query("SELECT s FROM Student s WHERE s.grade=:pGrade")
List<Student> findAllEqualsByGrade(@Param("pGrade") Integer grade);


@Query("SELECT new com.tpe.dto.StudentDTO(s) FROM Student s WHERE s.id=:id")
    Optional<StudentDTO> findStudentDTOById(@Param( "id") Long id);




}
