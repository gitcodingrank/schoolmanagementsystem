package com.school.service;

import java.util.List;

import com.school.entity.School;
import com.school.entity.SchoolClass;
import com.school.exception.SchoolClassNotFoundException;
import com.school.exception.SchoolNotFoundException;

public interface SchoolService {
	
	School registerSchool(School school);
	School getSchoolBySchoolId(Integer schoolId) throws SchoolNotFoundException;
	List<School> getAllSchools() throws SchoolNotFoundException;
	School updateSchoolBySchoolId(School school) throws SchoolNotFoundException;
	School deleteSchoolBySchoolId(Integer schoolId)throws SchoolNotFoundException;
	
	//School Class Related Work?
	List<SchoolClass> getAllSchoolClasssesBySchoolId(Integer schoolId) throws SchoolNotFoundException;
	
}
