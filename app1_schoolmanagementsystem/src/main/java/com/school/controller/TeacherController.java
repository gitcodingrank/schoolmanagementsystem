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

import com.school.entity.Student;
import com.school.entity.Teacher;
import com.school.service.TeacherService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
	
	@Autowired
	private TeacherService teacherService;
	
	@PostMapping("/register")
	public ResponseEntity<Teacher> registerTeacherHanlder(@Valid @RequestBody Teacher teacher){
		return new ResponseEntity<Teacher>(teacherService.registerTeacher(teacher) , HttpStatus.CREATED);
	}
	
	@PostMapping("/bulk-registeration")
	public ResponseEntity<List<Teacher>> bulkTeacherRegistrationHandler(@Valid @RequestBody List<Teacher> teacherList){
		return new ResponseEntity<List<Teacher>>(teacherService.bulkTeacherRegistration(teacherList) , HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Teacher>> getAllTeachersHandler(){
		return new ResponseEntity<List<Teacher>>(teacherService.getAllTeachers() , HttpStatus.CREATED);
	}
	
	@GetMapping("/{teacherCode}")
	public ResponseEntity<Teacher> getTeacherByTeacherCodeHandler(@PathVariable String teacherCode){
		return new ResponseEntity<Teacher>(teacherService.getTeacherByTeacherCode(teacherCode) , HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Teacher> updateTeacherByTeacherId(@Valid @RequestBody Teacher teacher){
		return new ResponseEntity<Teacher>(teacherService.updateTeacherById(teacher) , HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{teacherCode}")
	public ResponseEntity<Teacher> deleteTeacherByTeacherCodeHandler(@PathVariable String teacherCode){
		return new ResponseEntity<Teacher>(teacherService.deleteTeacherByTeacherCode(teacherCode) , HttpStatus.CREATED);
	}

}
