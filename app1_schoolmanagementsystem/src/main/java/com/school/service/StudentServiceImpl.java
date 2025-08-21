package com.school.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.entity.Department;
import com.school.entity.Role;
import com.school.entity.Student;
import com.school.exception.DepartmentNotFoundException;
import com.school.exception.UserNotFoundException;
import com.school.repository.DepartmentRepository;
import com.school.repository.StudentRepository;
import com.school.utility.UserUtility;

@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private EmailService emailService;

	@Override
	public Student registerStudent(Student student) {
	    String rollNumber;
	    do {
	        rollNumber = UserUtility.generateStudentRollNumber();
	    } while (studentRepository.existsByStudentRollNumber(rollNumber));

	    student.setStudentRollNumber(rollNumber);
	    student.setRole(Role.STUDENT);
	    Student save = studentRepository.save(student);
	    emailService.sendRegistrationEmail(student.getEmail(), student.getFirstName());
	    return save;
	}
	
	@Override
	public List<Student> bulkStudentRegistration(List<Student> students) {
		for(Student student: students) {
			String rollNumber;
			do {
			     rollNumber = UserUtility.generateStudentRollNumber();
			   } while (studentRepository.existsByStudentRollNumber(rollNumber));
			student.setRole(Role.STUDENT);
			student.setStudentRollNumber(rollNumber);
		}
		return studentRepository.saveAll(students);
	}
	
	@Override
	public List<Student> getAllStudent() throws UserNotFoundException {
		return studentRepository.findAll();
	}
	
	@Override
	public Student getStudentByRollNumber(String rollNumber) throws UserNotFoundException {
		return studentRepository.findByStudentRollNumber(rollNumber.trim()).orElseThrow(()->new UserNotFoundException("Invalid Roll Number "+rollNumber));
	}
	
	@Override
	public Student deleteStudentByRollNumber(String rollNumber) throws UserNotFoundException {
		Student student = getStudentByRollNumber(rollNumber);
		studentRepository.deleteById(student.getId());
		return student;
		
	}

	@Override
	public Student updateStudentByRollNumber(Student student) throws UserNotFoundException {
		studentRepository.findByStudentRollNumber(student.getStudentRollNumber()).
				orElseThrow(()->new UserNotFoundException("Invalid Student Roll Number to Update, Please try again with valid."));
		return studentRepository.save(student);
	}

	@Override
	public String addStudentToDepartment(String studentRollNumber, Integer departmentId)
			throws DepartmentNotFoundException, UserNotFoundException {
		Student student = getStudentByRollNumber(studentRollNumber);
		Department department = departmentRepository.findById(departmentId).orElseThrow(()->new DepartmentNotFoundException("Invalid Department Id "+departmentId));
		student.setDepartment(department);
		Set<Student> students = department.getStudents();
		students.add(student);
		department.setStudents(students);
		
		studentRepository.save(student);
		departmentRepository.save(department);
		return student.getFirstName()+" has added to department "+department.getDepartmentName()+" successfully.";
	}

	@Override
	public List<Student> getAllStudentsUnderDepartment(Integer departmentId)
			throws UserNotFoundException, DepartmentNotFoundException {
		Department department = departmentRepository.findById(departmentId).orElseThrow(()->new DepartmentNotFoundException("Invalid Department Id "+departmentId));
		List<Student> list = department.getStudents().stream().toList();
		if(list.isEmpty()) throw new UserNotFoundException("No Students Found under Department:-"+department.getDepartmentName());
		return list;
	}

	@Override
	public String removeStudentFromDepartment(String studentRollNumber, Integer departmentId)
			throws DepartmentNotFoundException, UserNotFoundException {
		Department department = departmentRepository.findById(departmentId).orElseThrow(()->new DepartmentNotFoundException("Invalid Department Id "+departmentId));
		Student student = getStudentByRollNumber(studentRollNumber);
		department.getStudents().removeIf(s->s.getStudentRollNumber()==student.getStudentRollNumber());
		student.setDepartment(null);
		departmentRepository.save(department);
		updateStudentByRollNumber(student);
		return student.getFirstName()+" has removed from the department "+department.getDepartmentName()+" successfully.";
	}

}
