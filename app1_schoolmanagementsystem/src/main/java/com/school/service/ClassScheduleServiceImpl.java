package com.school.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.entity.ClassSchedule;
import com.school.entity.Section;
import com.school.entity.Subject;
import com.school.exception.ClassScheduleNotFoundException;
import com.school.repository.ClassScheduleRepository;
import com.school.repository.SectionRepository;
import com.school.repository.SubjectRepository;

@Service
public class ClassScheduleServiceImpl implements ClassScheduleService {
	
	@Autowired
	private ClassScheduleRepository classScheduleRepository;
	
	@Autowired
	private SectionService sectionService;
	
	
	@Autowired
	private SubjectService subjectService;

	@Override
	public ClassSchedule createClassSchedule(ClassSchedule classSchedule, Integer sectionId, Integer subjectCode) throws ClassNotFoundException {
		Section section = sectionService.getSectionBySectionId(sectionId);
		Subject subject = subjectService.getSubjectBySubjectCode(subjectCode);
		classSchedule.setSection(section);
		classSchedule.setSubject(subject);
		
		Set<ClassSchedule> classScheduleList = section.getClassScheduleList();
		classScheduleList.add(classSchedule);
		section.setClassScheduleList(classScheduleList);
		
		return classScheduleRepository.save(classSchedule);
	}

	@Override
	public ClassSchedule getClassScheduleByClassScheduleId(Integer classScheduleId) throws ClassNotFoundException {
		return classScheduleRepository.findById(classScheduleId).orElseThrow(()->new ClassNotFoundException("Invalid class schedule id "+classScheduleId));
	}

	@Override
	public List<ClassSchedule> getAllClassSchedules() throws ClassNotFoundException {
		List<ClassSchedule> all = classScheduleRepository.findAll();
		if(all.isEmpty()) throw new ClassScheduleNotFoundException("No Class schedules found...");
		return all;
	}

	@Override
	public ClassSchedule updateClassScheduleById(ClassSchedule classSchedule) throws ClassNotFoundException {
		getClassScheduleByClassScheduleId(classSchedule.getClassScheduleId());
		return classScheduleRepository.save(classSchedule);
	}

	@Override
	public ClassSchedule deleteClassScheduleById(Integer classScheduleId) throws ClassNotFoundException {
		ClassSchedule classSchedule = getClassScheduleByClassScheduleId(classScheduleId);
		classScheduleRepository.deleteById(classScheduleId);
		return classSchedule;
	}

}
