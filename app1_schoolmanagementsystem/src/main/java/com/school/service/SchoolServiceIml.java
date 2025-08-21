package com.school.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.entity.School;
import com.school.entity.SchoolClass;
import com.school.exception.SchoolClassNotFoundException;
import com.school.exception.SchoolNotFoundException;
import com.school.exception.SchoolRepository;
import com.school.repository.SchoolClassRepository;

@Service
public class SchoolServiceIml implements SchoolService {

	@Autowired
	private SchoolRepository schoolRepository;
	
	@Autowired
	private SchoolClassRepository schoolClassRepository;
	
	
	@Override
	public School registerSchool(School school) {
		return schoolRepository.save(school);
	}

	@Override
	public School getSchoolBySchoolId(Integer schoolId) throws SchoolNotFoundException {
		return schoolRepository.findById(schoolId).orElseThrow(()->new SchoolNotFoundException("Invalid School Id "+schoolId));
	}

	@Override
	public List<School> getAllSchools() throws SchoolNotFoundException {
		List<School> all = schoolRepository.findAll();
		if(all.isEmpty()) throw new SchoolNotFoundException("No Schools Found....");
		return all;
	}

	@Override
	public School updateSchoolBySchoolId(School school) throws SchoolNotFoundException {
		getSchoolBySchoolId(school.getSchoolId());
		return schoolRepository.save(school);
	}

	@Override
	public School deleteSchoolBySchoolId(Integer schoolId) throws SchoolNotFoundException {
		School school = getSchoolBySchoolId(schoolId);
		schoolRepository.deleteById(schoolId);
		return school;
	}

	@Override
	public List<SchoolClass> getAllSchoolClasssesBySchoolId(Integer schoolId) throws SchoolNotFoundException {
		School school = getSchoolBySchoolId(schoolId);
		Set<SchoolClass> classList = school.getClassList();
		if(classList.isEmpty()) throw new SchoolNotFoundException("No Classes Found Under School "+school.getSchoolName());
		return classList.stream().toList();
	}

}
