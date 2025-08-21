package com.school.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.entity.Department;
import com.school.exception.DepartmentNotFoundException;
import com.school.repository.DepartmentRepository;

@Service
public class DepartmentServiceImp implements DepartmentService {
	
	@Autowired
	private DepartmentRepository departmentRepository;

	@Override
	public Department createDepartment(Department department) {
		return departmentRepository.save(department); 
	}

	@Override
	public List<Department> getAllDepartments() throws DepartmentNotFoundException {
		List<Department> all = departmentRepository.findAll();
		if(all.isEmpty()) throw new DepartmentNotFoundException("No Department Found....");
		return all;
	}

	@Override
	public Department getDepartmentByDepartmentById(Integer departmentId) throws DepartmentNotFoundException {
		return departmentRepository.findById(departmentId).orElseThrow(()->new DepartmentNotFoundException("Invalid Department Id "+departmentId));
	}

	@Override
	public Department updateDepartmentByDepartmentId(Department department) throws DepartmentNotFoundException {
		getDepartmentByDepartmentById(department.getDepartmentId());
		return departmentRepository.save(department);
	}

	@Override
	public Department deleteDepartmentByDepartmentId(Integer departmentId) throws DepartmentNotFoundException {
		Department department = getDepartmentByDepartmentById(departmentId);
		departmentRepository.deleteById(departmentId);
		return department;
	}

}
