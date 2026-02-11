package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;

@RestController
@RequestMapping("/Department")
public class DepartmentController {
	
	@Autowired
	private DepartmentService service;
	
	@PostMapping
	public Department createDepartment(@RequestBody Department dept) {
		return service.savedepartment(dept);
	}
	
	@GetMapping
	public List<Department> getAll(){
		return service.getAllDepartment();
	}

}
