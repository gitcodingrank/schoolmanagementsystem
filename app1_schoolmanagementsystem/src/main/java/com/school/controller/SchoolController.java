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

import com.school.entity.School;
import com.school.entity.SchoolClass;
import com.school.service.SchoolService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/schools")
public class SchoolController {
	
	@Autowired
	private SchoolService schoolService;
	
	@PostMapping("/register")
	public ResponseEntity<School> registerSchoolHandler(@Valid @RequestBody School school){
		return new ResponseEntity<School>(schoolService.registerSchool(school), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<School>> getAllSchoolHandler(){
		return new ResponseEntity<List<School>>(schoolService.getAllSchools(), HttpStatus.OK);
	}
	
	@GetMapping("/{schoolId}")
	public ResponseEntity<School> getSchoolBySchoolIdHandler(@PathVariable Integer schoolId){
		return new ResponseEntity<School>(schoolService.getSchoolBySchoolId(schoolId), HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<School> updateSchoolBySchoolIdHandler(@Valid @RequestBody School school){
		return new ResponseEntity<School>(schoolService.updateSchoolBySchoolId(school), HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{schoolId}")
	public ResponseEntity<School> deleteSchoolBySchoolIdHandler(@PathVariable Integer schoolId){
		return new ResponseEntity<School>(schoolService.deleteSchoolBySchoolId(schoolId), HttpStatus.CREATED);
	}
	
	//School Class Related EndPoints:
	@GetMapping("/classes/{schoolId}")
	public ResponseEntity<List<SchoolClass>> getAllSchoolClassesUnderSchool(@PathVariable Integer schoolId){
		return new ResponseEntity<List<SchoolClass>>(schoolService.getAllSchoolClasssesBySchoolId(schoolId), HttpStatus.OK);
	}

	
	
	
}
