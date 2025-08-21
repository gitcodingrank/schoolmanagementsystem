package com.school.service;

import java.util.LinkedHashSet;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.entity.SchoolClass;
import com.school.entity.Section;
import com.school.entity.Student;
import com.school.exception.SchoolClassNotFoundException;
import com.school.exception.SectionNotFoundException;
import com.school.exception.UserNotFoundException;
import com.school.repository.SchoolClassRepository;
import com.school.repository.SectionRepository;
import com.school.repository.StudentRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class SectionServiceImpl implements SectionService {
	
	@Autowired
	private SectionRepository sectionRepository;
	
	@Autowired
	private SchoolClassRepository schoolClassRepository;
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Section addSection(Section section, Integer classId) throws SchoolClassNotFoundException, SectionNotFoundException {
		SchoolClass schoolClass = schoolClassRepository.findById(classId).orElseThrow(()->new SchoolClassNotFoundException("Invalid Class Id "+classId));
		section.setClassName(schoolClass);
		schoolClass.getSectionList().add(section);
		
		String str = section.getSectionName().split("-")[0];
		if(!str.equalsIgnoreCase(schoolClass.getClassName())) {
			throw new SectionNotFoundException("Invalid Section Name "+section.getSectionName()+" for class "+schoolClass.getClassName());
		}
		
		boolean isSectionAlreadyExists = sectionRepository.findAll().stream().anyMatch(s->s.getSectionName().equalsIgnoreCase(section.getSectionName()));
		if(isSectionAlreadyExists) throw new SectionNotFoundException("Section already exists.");

		return sectionRepository.save(section);
	}

	@Override
	public List<Section> getAllSections() throws SectionNotFoundException {
		
		List<Section> all = sectionRepository.findAll();
		if(all.isEmpty()) throw new SectionNotFoundException("No Sections Found....");
		
		return all;
	}

	@Override
	public Section getSectionBySectionId(Integer sectionId) throws SectionNotFoundException {
		return sectionRepository.findById(sectionId).orElseThrow(()->new SectionNotFoundException("Invalid Section Id "+sectionId));
	}

	@Override
	public Section updateSectionBySectionId(Section section) throws SectionNotFoundException {
		getSectionBySectionId(section.getSectionId());
		return sectionRepository.save(section);
	}

	@Override
	public Section deleteSectionBySectionId(Integer sectionId) throws SectionNotFoundException {
		Section section = getSectionBySectionId(sectionId);
		sectionRepository.deleteById(sectionId);
		return section;
	}

	@Override
	public String addStudentToSection(String studentRollNumber, Integer sectionId)
			throws UserNotFoundException, SectionNotFoundException {
		Student student = studentRepository.findByStudentRollNumber(studentRollNumber).orElseThrow(()->new UserNotFoundException("Invalid Student Roll Number "+studentRollNumber));
		Section section = getSectionBySectionId(sectionId);
		
		
		boolean isStudentExists = section.getStudentList().stream().anyMatch(s->s.getStudentRollNumber().equalsIgnoreCase(studentRollNumber));
		if(isStudentExists) throw new UserNotFoundException("Can't add as Student: "+student.getFirstName()+" has already added to the Section: "+section.getSectionName());
		
		section.getStudentList().add(student);
		Set<Section> sections = student.getSections();
		sections.add(section);
		student.setSections(sections);
		
		student.setSchool(section.getClassName().getSchool());
		student.setSchoolClass(section.getClassName());
		
		sectionRepository.save(section);
		studentRepository.save(student);
		return "Student: "+student.getFirstName()+" has added to the Section: "+section.getSectionName();
	}

	@Override
	public String addBulkStudentsToSection(List<String> studentRollNumbers, Integer sectionId)
	        throws UserNotFoundException, SectionNotFoundException {

	    Section section = sectionRepository.findById(sectionId)
	            .orElseThrow(() -> new SectionNotFoundException("Section not found with ID: " + sectionId));

	    List<Student> students = studentRepository.findAllByStudentRollNumberIn(studentRollNumbers);

	    // Validate that all roll numbers exist
	    Set<String> foundRollNumbers = students.stream()
	                                           .map(Student::getStudentRollNumber)
	                                           .collect(Collectors.toSet());

	    List<String> notFound = studentRollNumbers.stream()
	                                              .filter(r -> !foundRollNumbers.contains(r))
	                                              .collect(Collectors.toList());

	    if (!notFound.isEmpty()) {
	        throw new UserNotFoundException("These roll numbers are invalid: " + String.join(", ", notFound));
	    }

	    // Assign section to each student (owning side)
	    for (Student student : students) {
	        Set<Section> sections = student.getSections();
	        sections.add(section);
	        student.setSections(sections);
	    }

	    // Add students to section's student list (inverse side)
	    if (section.getStudentList() == null) {
	        section.setStudentList(new LinkedHashSet<>());
	    }
	    section.getStudentList().addAll(students);

	    // Save both sides if necessary
	    sectionRepository.save(section);
	    studentRepository.saveAll(students);

	    return students.size() + " students added to section " + section.getSectionName() + " successfully.";
	}


}
