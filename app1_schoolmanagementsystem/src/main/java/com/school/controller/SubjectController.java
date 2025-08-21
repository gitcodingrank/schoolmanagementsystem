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

import com.school.entity.Subject;
import com.school.service.SubjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
	
	@Autowired
	private SubjectService subjectService;
	
	@PostMapping("/add")
	public ResponseEntity<Subject> addSubjectHandler(@Valid @RequestBody Subject subject){
		return new ResponseEntity<Subject>(subjectService.addSubject(subject), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Subject>> getAllSubjectsHandler(){
		return new ResponseEntity<List<Subject>>(subjectService.getAllSubjects(), HttpStatus.OK);
	}
	
	@GetMapping("/{subjectCode}")
	public ResponseEntity<Subject> getSubjectBySubjectCodeHandler(@PathVariable Integer subjectCode){
		return new ResponseEntity<Subject>(subjectService.getSubjectBySubjectCode(subjectCode), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Subject> updateSubjectBySubjectCodeHandler(@Valid @RequestBody Subject subject){
		return new ResponseEntity<Subject>(subjectService.updateSubjectBySubjectCode(subject), HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/{subjectCode}")
	public ResponseEntity<Subject> deleteSubjectBySubjectCodeHandler(@PathVariable Integer subjectCode){
		return new ResponseEntity<Subject>(subjectService.deletesSubjectBySubjectCode(subjectCode), HttpStatus.OK);
	}
	

}
