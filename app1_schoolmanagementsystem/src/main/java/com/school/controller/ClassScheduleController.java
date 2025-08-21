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

import com.school.entity.ClassSchedule;
import com.school.service.ClassScheduleService;

@RestController
@RequestMapping("/classschedules")
public class ClassScheduleController {	
	
	@Autowired
	private ClassScheduleService classScheduleService;
	
	@PostMapping("/create/{sectionId}/{subjectCode}")
	public ResponseEntity<ClassSchedule> createClassScheduleHandler(@RequestBody ClassSchedule classSchedule, @PathVariable Integer sectionId, @PathVariable Integer subjectCode) throws ClassNotFoundException{
		return new ResponseEntity<ClassSchedule>(classScheduleService.createClassSchedule(classSchedule, sectionId, subjectCode), HttpStatus.CREATED);
	}
	
	@GetMapping("/{classScheduleId}")
	public ResponseEntity<ClassSchedule> getClassScheduleByClassScheduleIdHandler(@PathVariable Integer classScheduleId) throws ClassNotFoundException{
		return new ResponseEntity<ClassSchedule>(classScheduleService.getClassScheduleByClassScheduleId(classScheduleId), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<ClassSchedule>> getAllClassSchedulesHandler() throws ClassNotFoundException{
		return new ResponseEntity<List<ClassSchedule>>(classScheduleService.getAllClassSchedules(), HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ClassSchedule> updateClassScheduleByIdHandler(@RequestBody ClassSchedule classSchedule) throws ClassNotFoundException{
		return new ResponseEntity<ClassSchedule>(classScheduleService.updateClassScheduleById(classSchedule), HttpStatus.CREATED);
	}
	
	@DeleteMapping("/{classScheduleId}")
	public ResponseEntity<ClassSchedule> deleteClassScheduleByClassScheduleIdHandler(@PathVariable Integer classScheduleId) throws ClassNotFoundException{
		return new ResponseEntity<ClassSchedule>(classScheduleService.deleteClassScheduleById(classScheduleId), HttpStatus.CREATED);
	}
	
}
