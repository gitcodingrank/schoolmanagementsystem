package com.school.service;

import java.util.List;

import com.school.entity.ClassSchedule;

public interface ClassScheduleService {
	
	ClassSchedule createClassSchedule(ClassSchedule classSchedule, Integer sectionId, Integer subjectCode) throws ClassNotFoundException;
	ClassSchedule getClassScheduleByClassScheduleId(Integer classScheduleId) throws ClassNotFoundException;
	List<ClassSchedule> getAllClassSchedules() throws ClassNotFoundException;
	ClassSchedule updateClassScheduleById(ClassSchedule classSchedule) throws ClassNotFoundException;
	ClassSchedule deleteClassScheduleById(Integer classScheduleId) throws ClassNotFoundException;
	

}
