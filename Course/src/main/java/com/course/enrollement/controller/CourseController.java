package com.course.enrollement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.course.enrollement.Entity.Course;
import com.course.enrollement.Response.Response;
import com.course.enrollement.Service.CourseService;

@RestController
public class CourseController {
	@Autowired
	private CourseService courseService;
	@PostMapping("/courses/addAllCourses")
	public ResponseEntity<Response<List<Course>>> addAllCourse(@RequestBody List<Course> courses){
		return courseService.addAllCourses(courses);
	}

}
