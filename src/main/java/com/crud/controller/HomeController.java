package com.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.crud.model.Student;
import com.crud.service.UserService;


@Controller
public class HomeController {
	
	@Autowired
	private UserService userservice;
	
	@GetMapping("/")
	public String home(Model model) {
		System.out.println("Hello World");
		model.addAttribute("student", new Student());
		return "Student_form";
	}
	
	@PostMapping("/savestudent")	
	public String saveStudentDataString(@ModelAttribute("student") Student student) {
		userservice.saveData(student);
		return "redirect:/allstudent";
		}
	
	@GetMapping("/allstudent")
	public String allStudent(Model model) {
	List<Student> allStudent = userservice.getAllStudent();
	model.addAttribute("studentList",allStudent);
	
	return "showstudent";
	}
	
	@GetMapping("/getstudentdata/(id)")
	public String getStudentData(@PathVariable long id,Model model) {
		Student studentData = userservice.getStudentData(id);
		System.out.println(studentData.getName());
		model.addAttribute("studentData", studentData);
		return "viewStudent";
	}
}

