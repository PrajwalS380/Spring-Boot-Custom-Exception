package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;

@RestController
//@Controller & @ResponseBody
public class StudentController {
	
	@Autowired
	StudentService studentService;

	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable int id) {
		//System.out.println(id);
		return studentService.getStudentById(id);
	}
}