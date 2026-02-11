package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepo;

@Service
public class DepartmentService {
	
	@Autowired
	private DepartmentRepo Deptrepo;
	
	public Department savedepartment(Department dept) {
		return Deptrepo.save(dept);
		
	}
	
	public List<Department> getAllDepartment(){
		return Deptrepo.findAll();
	}
	
	
}
