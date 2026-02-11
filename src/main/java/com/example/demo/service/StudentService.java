package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.DepartmentRepo;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository Studentrepo;
	
	
	
	public Student savestudent(Student student) {
		return Studentrepo.save(student);
	}
	
	public List<Student> getAllStudents(){
		return Studentrepo.findAll();
	}
	
	public Student getStudentbyId(Long id) {
		return Studentrepo.findById(id).orElse(null);
		
	}
	
	
	public void deletebyid(Long id) {
		Studentrepo.delete(getStudentbyId(id));
	}
	
	public Student updateStudent(Long id, Student s) {
		Student existing=getStudentbyId(id);
		
		existing.setStudent_name(s.getStudent_name());
		existing.setStudent_email(s.getStudent_email());
		
		return Studentrepo.save(existing);
	}

}
