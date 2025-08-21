package com.school.service;

import java.util.List;

import com.school.entity.Subject;
import com.school.exception.SubjectNotFoundException;

public interface SubjectService {
	
	Subject addSubject(Subject subject);
	Subject getSubjectBySubjectCode(Integer subjectCode) throws SubjectNotFoundException;
	List<Subject> getAllSubjects() throws SubjectNotFoundException;
	Subject updateSubjectBySubjectCode(Subject subject) throws SubjectNotFoundException;
	Subject deletesSubjectBySubjectCode(Integer subjectCode) throws SubjectNotFoundException;

}
