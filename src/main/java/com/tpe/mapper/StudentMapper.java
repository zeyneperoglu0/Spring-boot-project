package com.tpe.mapper;

import com.tpe.domain.Student;
import com.tpe.dto.StudentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(source ="firstName", target = "firstName")
    StudentDTO toDTO (Student student);



}
