package com.school.service;

import java.util.List;

import com.school.entity.Department;
import com.school.exception.DepartmentNotFoundException;

public interface DepartmentService {
	
	Department createDepartment(Department department);
	List<Department> getAllDepartments() throws DepartmentNotFoundException;
	Department getDepartmentByDepartmentById(Integer departmentId)throws DepartmentNotFoundException;
	Department updateDepartmentByDepartmentId(Department department) throws DepartmentNotFoundException;
	Department deleteDepartmentByDepartmentId(Integer departmentId) throws DepartmentNotFoundException;

}
