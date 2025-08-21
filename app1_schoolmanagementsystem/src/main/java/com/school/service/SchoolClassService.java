package com.school.service;

import java.util.List;

import com.school.entity.SchoolClass;
import com.school.exception.SchoolClassNotFoundException;
import com.school.exception.SchoolNotFoundException;

public interface SchoolClassService {
	SchoolClass createSchoolClass(SchoolClass schoolClass, Integer schoolId) throws SchoolNotFoundException;
	List<SchoolClass> getAllSchoolClassses() throws SchoolClassNotFoundException;
	SchoolClass getSchoolClassByClassId(Integer classId) throws SchoolClassNotFoundException;
	SchoolClass updateSchoolClassByClassId(SchoolClass schoolClass) throws SchoolClassNotFoundException;
	SchoolClass deleteSchoolClassByClassId(Integer classId)throws SchoolClassNotFoundException;
}
