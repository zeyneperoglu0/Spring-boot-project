package com.tpe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice

public class GlobalExceptionHandler {
@ExceptionHandler(ConflictException.class)
    public ResponseEntity<Map<String,String>> handleConflict (ConflictException ex){

  Map<String,String> map = new HashMap<>();
  map.put("message",ex.getMessage());
  map.put("status","false");
  return new ResponseEntity<>(map, HttpStatus.CONFLICT);

}


    //Kayit bulunamadiysa (404 Not Found)

@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<Map<String,String>> handleNotFound (ResourceNotFoundException ex){
    Map<String,String> map= new HashMap<>();
map.put("message",ex.getMessage());
map.put("status","false");
return new ResponseEntity<>(map, HttpStatus.NOT_FOUND);
}









}
