package com.crud.service;

import java.util.List;

import com.crud.model.Student;


public interface UserService {

	public void saveData(Student student);
	public List<Student> getAllStudent();
	public Student getStudentData(long id);
	public void deleteStudent(long id);
}
