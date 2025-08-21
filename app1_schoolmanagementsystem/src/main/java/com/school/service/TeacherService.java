package com.school.service;

import java.util.List;

import com.school.entity.Teacher;
import com.school.exception.UserNotFoundException;

public interface TeacherService {
	
	Teacher registerTeacher(Teacher teacher);
	List<Teacher> bulkTeacherRegistration(List<Teacher> teachers);
	List<Teacher> getAllTeachers()throws UserNotFoundException;
	Teacher getTeacherByTeacherCode(String teacherCode)throws UserNotFoundException;
	Teacher updateTeacherById(Teacher teacher) throws UserNotFoundException;
	Teacher deleteTeacherByTeacherCode(String teacherCode)throws UserNotFoundException;
}
