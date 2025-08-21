package com.school.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.entity.Department;
import com.school.service.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	
	@Autowired
	private DepartmentService departmentService;
	
	@PostMapping("/create")
	public ResponseEntity<Department> createDepartmentHandler(@Valid @RequestBody Department department){
		return new ResponseEntity<Department>(departmentService.createDepartment(department), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Department>> getAllDepartmentsHandler(){
		return new ResponseEntity<List<Department>>(departmentService.getAllDepartments(), HttpStatus.OK);
	}
	
	@GetMapping("/{departmentId}")
	public ResponseEntity<Department> getDepartmentByDepartmentIdHandler(@PathVariable Integer departmentId){
		return new ResponseEntity<Department>(departmentService.getDepartmentByDepartmentById(departmentId), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Department> updateDepartmentByDepartmentIdHandler(@Valid @RequestBody Department department){
		return new ResponseEntity<Department>(departmentService.updateDepartmentByDepartmentId(department), HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{departmentId}")
	public ResponseEntity<Department> deleteDepartmentByDepartmentIdHandler(@PathVariable Integer departmentId){
		return new ResponseEntity<Department>(departmentService.deleteDepartmentByDepartmentId(departmentId), HttpStatus.OK);
	}

}
