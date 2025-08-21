package com.school.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.entity.Subject;
import com.school.exception.SubjectNotFoundException;
import com.school.repository.SubjectRepository;

@Service
public class SubjectServiceImpl implements SubjectService {
	
	@Autowired
	private SubjectRepository subjectRepository;

	@Override
	public Subject addSubject(Subject subject) {
		return subjectRepository.save(subject);
	}

	@Override
	public Subject getSubjectBySubjectCode(Integer subjectCode) throws SubjectNotFoundException {
		return subjectRepository.findById(subjectCode).orElseThrow(()->new SubjectNotFoundException("Invalid Subject Code "+subjectCode));
	}

	@Override
	public List<Subject> getAllSubjects() throws SubjectNotFoundException {
		List<Subject> all = subjectRepository.findAll();
		if(all.isEmpty()) throw new SubjectNotFoundException("No Subject Found...");
		return all;
 	}

	@Override
	public Subject updateSubjectBySubjectCode(Subject subject) throws SubjectNotFoundException {
		getSubjectBySubjectCode(subject.getSubjectCode());
		return subjectRepository.save(subject);
	}

	@Override
	public Subject deletesSubjectBySubjectCode(Integer subjectCode) throws SubjectNotFoundException {
		Subject subject = getSubjectBySubjectCode(subjectCode);
		subjectRepository.deleteById(subjectCode);
		return subject;
	}

}
