package com.example.demo.service;

import java.util.HashMap;

import org.springframework.stereotype.Service;

import com.example.demo.exceptionhandling.InvalidIdException;
import com.example.demo.exceptionhandling.StudentNotFoundException;
import com.example.demo.model.Student;

@Service
public class StudentService {

	HashMap<Integer, Student> studentdb = new HashMap<Integer, Student>();

	public StudentService() {
		studentdb.put(1, new Student(101, "abc"));
		studentdb.put(2, new Student(102, "def"));
	}

	public Student getStudentById(int id) {
		if (id <= 0) {
			throw new InvalidIdException("Inavlid ID");
		}else if(!studentdb.containsKey(id)) {
			throw new StudentNotFoundException("Student Not Found");
		}
		else {
			return studentdb.get(id);
		}
	}
}
