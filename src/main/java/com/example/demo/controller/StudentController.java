package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Student")
public class StudentController {
	
	@Autowired
	private StudentService service; 
	
	//add 
	
	@PostMapping
	public Student createStudent(@RequestBody Student student) {
		return service.savestudent(student);
	}
	
	@GetMapping
	public List<Student> getstudents(){
		return service.getAllStudents();
		
	}
	
	@GetMapping("/{id}")
	public Student getByStudentId(@Valid @PathVariable Long Student_id ) {
		return service.getStudentbyId(Student_id);
	}
	
	@PutMapping("/{id}")
	public Student updateStudentbyid(@Valid @RequestBody Long id) {
		return service.getStudentbyId(id);
	}
	
	

}
