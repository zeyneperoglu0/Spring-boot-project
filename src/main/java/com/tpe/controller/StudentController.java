package com.tpe.controller;

import com.tpe.domain.Student;
import com.tpe.dto.StudentDTO;
import com.tpe.service.StudentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
//@Slf4j //loglamanın kısa yolu
@RestController//JSON dönecek
@RequestMapping("/students")
public class StudentController {

 Logger logger = LoggerFactory.getLogger(StudentController.class);
 @Autowired
 private StudentService studentService;

 @GetMapping
    public ResponseEntity<List<Student>> getAll(){
     List<Student> students = studentService.getAll();

     return  ResponseEntity.ok(students);//body , status code,header bunlar gıder
 }

 // ******************************** createStudent() *****************************
 @PostMapping //Yeni kayit istegi (POST) http://localhost:8081/students + POST
 //RequestBody : Gelen JSON verisini Java Student objesine cevirir
 public ResponseEntity<Map<String, String>> createStudent(@Valid @RequestBody Student student) {
studentService.createStudent(student);
Map<String,String> map = new HashMap<>();
map.put("message","student is created successully");
 map.put("status","true");
 return new ResponseEntity<>(map, HttpStatus.CREATED);

 }


 // ******************************** *********************************************
//Senaryo: Veritabanındaki bir öğrenciyi ID'si ile çağırmayı öğreneceğiz.
// Bunu yaparken Postman'de iki farklı tarzda kapı çalabiliriz:

// 1. YÖNTEM: RequestParam (Sorgu Parametresi)
// Not : Get Student BY ID with RequestParam *******************************************

@GetMapping("/query")//Id ile veri alma (GET) http://localhost:8081/students/query?id=1
public ResponseEntity<Student> getStudent (@RequestParam("id") Long id){
 //RequestParam URL'deki ? isaretinden sonra gelen id=1 kismini yakalar
 //Eger URL'de ?studentId=1 yazsaydik, burayi da @RequestParam("studentId") seklinde yazardik

Student student = studentService.findStudent(id);
 return ResponseEntity.ok(student);

}

 // 2. YÖNTEM: PathVariable (Yol Değişkeni)
//Not: Get Student by ID with PathVariable *********************************************

 @GetMapping("/{id}")//Adres üzerinden veri alma http://localhost:8081/students
 public ResponseEntity<Student> getStudentByPath(@PathVariable("id") Long id){
  //PathVariable URL'in bir parcasi olan /{id} degerini yakalar

  Student student = studentService.findStudent(id);

return ResponseEntity.ok(student);


 }

@DeleteMapping("/{id}")
 public ResponseEntity<Map<String,String>> deleteStudent(@PathVariable Long id){
studentService.deleteStudent(id);

Map<String,String> map = new HashMap<>();
map.put("message", "Student is deleted successfully");
map.put("status" , "true");

return ResponseEntity.ok(map);
}

@PutMapping("/{id}")
public ResponseEntity<String> updateStudent(@PathVariable Long id, @RequestBody StudentDTO studentDTO){
studentService.updateStudent(id,studentDTO);
String message ="Student is updated successfully";
return  new ResponseEntity<>(message,HttpStatus.OK);
}

@GetMapping("/page")
 public ResponseEntity<Page<Student>> getAllWithPage(
        @RequestParam("page") int page,
        @RequestParam("size") int size,
        @RequestParam("sort") String prop,
        @RequestParam("direction") Sort.Direction direction
        ){

 Pageable pageable = PageRequest.of(page,size,Sort.by(direction,prop));
   Page<Student> studentPage = studentService.getAllWithPage(pageable);
return ResponseEntity.ok(studentPage);

}


@GetMapping(path = "/querylastName")
public ResponseEntity<List<Student>> getStudentByLastName(
        @RequestParam String lastName
){
 List<Student> list = studentService.findStudent(lastName);
 return ResponseEntity.ok(list);
}

@GetMapping(path = "/query/{grade}")
 public ResponseEntity<List<Student>> getStudentByGrade(
         @PathVariable Integer grade
){
  List<Student> list = studentService.findAllByGrade(grade);
  return ResponseEntity.ok(list);
}

@GetMapping(path = "/query/dto")
public ResponseEntity<StudentDTO> getStudentDTOById(
        @RequestParam("id") Long id
){
StudentDTO studentDTO = studentService.findStudentDTOById(id);

return ResponseEntity.ok(studentDTO);
}

@GetMapping("/welcome")
 public  String welcome (HttpServletRequest request){
  logger.warn("----------- Welcome {} ", request.getServletPath() );
return "Welcome to Student Controller";

}








}
