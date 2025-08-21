package com.school.entity;

import java.util.LinkedHashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Section {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sectionId;
	
	private String sectionName;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="class_id")
	private SchoolClass className;
	
	
	@JsonIgnore
	@ManyToMany
	@JoinTable(name="section_teacher", joinColumns = @JoinColumn(name="section_id"), 
	inverseJoinColumns = @JoinColumn(name="teacher_id"))
	private Set<Teacher> teachers = new LinkedHashSet<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "section")
	private Set<ClassSchedule> classScheduleList = new LinkedHashSet<>();
	
	@JsonIgnore
	@ManyToMany(mappedBy = "sections", cascade = CascadeType.ALL)
	private Set<Student> studentList = new LinkedHashSet<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "section")
	private Set<Assignment> assignmentList = new LinkedHashSet<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "section")
	private Set<Test> quizeList = new LinkedHashSet<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "section")
	private Set<Attendance> attendances = new LinkedHashSet<>();
	
}
