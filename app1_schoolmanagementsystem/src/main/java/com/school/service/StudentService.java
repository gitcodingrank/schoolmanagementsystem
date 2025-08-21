package com.school.service;

import java.util.List;

import com.school.entity.Student;
import com.school.entity.User;
import com.school.exception.DepartmentNotFoundException;
import com.school.exception.UserNotFoundException;

public interface StudentService {
	
	//Basic Operation for Student
	Student registerStudent(Student student);
	List<Student> bulkStudentRegistration(List<Student> students);
	List<Student> getAllStudent() throws UserNotFoundException;
	Student getStudentByRollNumber(String studentRollNumber) throws UserNotFoundException;
	Student updateStudentByRollNumber(Student student) throws UserNotFoundException;
	Student	deleteStudentByRollNumber(String studentRollNumber) throws UserNotFoundException;
	
	
	//Department Related Operations
	String addStudentToDepartment(String studentRollNumber, Integer departmentId) throws DepartmentNotFoundException, UserNotFoundException;
	List<Student> getAllStudentsUnderDepartment(Integer departmentId) throws UserNotFoundException, DepartmentNotFoundException;
	String removeStudentFromDepartment(String studentRollNumber, Integer departmentId) throws DepartmentNotFoundException, UserNotFoundException;
	

}
