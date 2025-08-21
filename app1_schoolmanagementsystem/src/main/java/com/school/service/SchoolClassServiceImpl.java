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
public class SchoolClassServiceImpl implements SchoolClassService{
	
	@Autowired
	private SchoolClassRepository schoolClassRepository;
	
	@Autowired
	private SchoolRepository schoolRepository;

	@Override
	public SchoolClass createSchoolClass(SchoolClass schoolClass, Integer schoolId)throws SchoolNotFoundException {
		School school = schoolRepository.findById(schoolId).orElseThrow(()->new SchoolNotFoundException("Invalid School Id "+schoolId));
		
		//before adding checking:
		boolean alreadyExists = school.getClassList().stream()
			    .anyMatch(c -> c.getClassName().equalsIgnoreCase(schoolClass.getClassName()));
		if(alreadyExists) throw new SchoolNotFoundException("It is already added with school, Can't add again.");

		//adding schoolclass to school and vice versa
		school.getClassList().add(schoolClass);
		schoolClass.setSchool(school);
		//schoolRepository.save(school);
		
		return schoolClassRepository.save(schoolClass);
	}

	@Override
	public List<SchoolClass> getAllSchoolClassses() throws SchoolClassNotFoundException {
		List<SchoolClass> all = schoolClassRepository.findAll();
		if(all.isEmpty()) throw new SchoolClassNotFoundException("No School Classes Found..");
		return all;
	}

	@Override
	public SchoolClass getSchoolClassByClassId(Integer classId) throws SchoolClassNotFoundException {
		return schoolClassRepository.findById(classId).orElseThrow(()->new SchoolClassNotFoundException("Invalid School Class Id "+classId));
	}

	@Override
	public SchoolClass updateSchoolClassByClassId(SchoolClass schoolClass) throws SchoolClassNotFoundException {
		getSchoolClassByClassId(schoolClass.getClassId());
		return schoolClassRepository.save(schoolClass);
	}

	@Override
	public SchoolClass deleteSchoolClassByClassId(Integer classId) throws SchoolClassNotFoundException {
		SchoolClass schoolClass = getSchoolClassByClassId(classId);
		schoolClassRepository.deleteById(classId);
		return schoolClass;
	}

}
