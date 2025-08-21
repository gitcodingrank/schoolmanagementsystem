package com.school.service;


import java.util.List;

import com.school.entity.Section;
import com.school.exception.SchoolClassNotFoundException;
import com.school.exception.SectionNotFoundException;
import com.school.exception.UserNotFoundException;

public interface SectionService {
	Section addSection(Section section, Integer classId) throws SchoolClassNotFoundException, SectionNotFoundException;
	List<Section> getAllSections() throws SectionNotFoundException;
	Section getSectionBySectionId(Integer sectionId) throws SectionNotFoundException;
	Section updateSectionBySectionId(Section section)throws SectionNotFoundException;
	Section deleteSectionBySectionId(Integer sectionId)throws SectionNotFoundException;
	
	//Student Related Services
	String addStudentToSection(String studentRollNumber, Integer sectionId)throws UserNotFoundException, SectionNotFoundException;
	String addBulkStudentsToSection(List<String> studentRollNumbers, Integer sectionId) throws UserNotFoundException, SectionNotFoundException;
}
