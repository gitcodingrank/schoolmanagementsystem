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

import com.school.entity.SchoolClass;
import com.school.service.SchoolClassService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/schoolclasses")
public class SchoolClassController {
	
	@Autowired
	private SchoolClassService schoolClassService;
	
	@PostMapping("/create/{schoolId}")
	public ResponseEntity<SchoolClass> createSchoolClassHandler(@Valid @RequestBody SchoolClass schoolClass, @PathVariable Integer schoolId){
		return new ResponseEntity<SchoolClass>(schoolClassService.createSchoolClass(schoolClass, schoolId), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<SchoolClass>> getAllSchoolClassesHandler(){
		return new ResponseEntity<List<SchoolClass>>(schoolClassService.getAllSchoolClassses(), HttpStatus.OK);
	}
	
	@GetMapping("/{classId}")
	public ResponseEntity<SchoolClass> getSchoolClassByClassIdHandler(@PathVariable Integer classId){
		return new ResponseEntity<SchoolClass>(schoolClassService.getSchoolClassByClassId(classId), HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<SchoolClass> updateSchoolClassByClassIdHandler(@Valid @RequestBody SchoolClass schoolClass){
		return new ResponseEntity<SchoolClass>(schoolClassService.updateSchoolClassByClassId(schoolClass), HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{classId}")
	public ResponseEntity<SchoolClass> deleteSchoolClassByClassIdHandler(@PathVariable Integer classId){
		return new ResponseEntity<SchoolClass>(schoolClassService.deleteSchoolClassByClassId(classId), HttpStatus.CREATED);
	}
	
	

}
