package com.school.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.entity.Section;
import com.school.service.SectionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/sections")
public class SectionController {
	
	@Autowired
	private SectionService sectionService;
	
	@PostMapping("/add/{classId}")
	public ResponseEntity<Section> addSectionHandler(@Valid @RequestBody Section section, @PathVariable Integer classId){
		return new ResponseEntity<Section>(sectionService.addSection(section, classId), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Section>> getAllSectionsHandler(){
		return new ResponseEntity<List<Section>>(sectionService.getAllSections(), HttpStatus.OK);
	}
	
	@GetMapping("/{sectionId}")
	public ResponseEntity<Section> getSectionBySectionIdHandler(@PathVariable Integer sectionId){
		return new ResponseEntity<Section>(sectionService.getSectionBySectionId(sectionId), HttpStatus.OK);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Section> updateSectionHandler(@Valid @RequestBody Section section){
		return new ResponseEntity<Section>(sectionService.updateSectionBySectionId(section), HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{sectionId}")
	public ResponseEntity<Section> deleteSectionBySectionIdHandler(@PathVariable Integer sectionId){
		return new ResponseEntity<Section>(sectionService.deleteSectionBySectionId(sectionId), HttpStatus.OK);
	}
	
	//Student Related EndPoints:
	@PatchMapping("/student/add-to-section/{studentRollNumber}/{sectionId}")
	public ResponseEntity<String> addStudentToSectionHandler(@PathVariable String studentRollNumber, @PathVariable Integer sectionId){
		return new ResponseEntity<String>(sectionService.addStudentToSection(studentRollNumber, sectionId), HttpStatus.CREATED);
	}
	
	@PutMapping("/bulk-students/add-to-section/{sectionId}")
	public ResponseEntity<String> addBulkStudentsToSectionHandler(@RequestBody List<String> studentRollNumbers, @PathVariable Integer sectionId){
		return new ResponseEntity<String>(sectionService.addBulkStudentsToSection(studentRollNumbers, sectionId), HttpStatus.CREATED);
	}
	

	
}
