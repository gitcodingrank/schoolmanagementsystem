package com.school.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.entity.Student;
import com.school.entity.User;
import com.school.service.StudentService;

import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/test")
	public ResponseEntity<String> testHandler(){
		return new ResponseEntity<String>("Tested...", HttpStatus.OK);
	}
	
	@PostMapping("/register")
	public ResponseEntity<Student> registerStudentHanlder(@Valid @RequestBody Student student){
		return new ResponseEntity<Student>(studentService.registerStudent(student) , HttpStatus.CREATED);
	}
	
	
	@PostMapping("/bulk-registeration")
	public ResponseEntity<List<Student>> bulkStudentRegistrationHandler(@Valid @RequestBody List<Student> studentList){
		return new ResponseEntity<List<Student>>(studentService.bulkStudentRegistration(studentList) , HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Student>> getAllStudentHanlder(){
		return new ResponseEntity<List<Student>>(studentService.getAllStudent() , HttpStatus.CREATED);
	}
	
	
	@GetMapping("/{rollNumber}")
	public ResponseEntity<Student> getStudentByRollNumberHandler(@PathVariable String rollNumber){
		return new ResponseEntity<Student>(studentService.getStudentByRollNumber(rollNumber) , HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Student> updateStudentByStudentRollNumberHandler(@Valid @RequestBody Student student){
		return new ResponseEntity<Student>(studentService.updateStudentByRollNumber(student) , HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{rollNumber}")
	public ResponseEntity<Student> deleteStudentByRollNumberHandler(@PathVariable String rollNumber){
		return new ResponseEntity<Student>(studentService.deleteStudentByRollNumber(rollNumber) , HttpStatus.CREATED);
	}
	
	//Department related EndPoints
	@PutMapping("/add-to-department/{studentRollNumber}/{departmentId}")
	public ResponseEntity<String> addStudentToDepartmentHandler(@PathVariable String studentRollNumber, @PathVariable Integer departmentId){
		return new ResponseEntity<String>(studentService.addStudentToDepartment(studentRollNumber, departmentId) , HttpStatus.CREATED);
	}
	
	@GetMapping("/department/{departmentId}")
	public ResponseEntity<List<Student>> getAllStudentsUnderDepartmentHandler(@PathVariable Integer departmentId){
		return new ResponseEntity<List<Student>>(studentService.getAllStudentsUnderDepartment(departmentId) , HttpStatus.OK);
	}
	
	@DeleteMapping("/delete-from-department/{studentRollNumber}/{departmentId}")
	public ResponseEntity<String> removeStudentFromDepartmentHandler(@PathVariable String studentRollNumber, @PathVariable Integer departmentId){
		return new ResponseEntity<String>(studentService.removeStudentFromDepartment(studentRollNumber, departmentId) , HttpStatus.CREATED);
	}
	
	
}
