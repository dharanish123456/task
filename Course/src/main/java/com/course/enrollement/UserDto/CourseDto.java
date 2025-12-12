package com.course.enrollement.UserDto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.course.enrollement.Entity.Course;
import com.course.enrollement.Repository.CourseRepository;

@Repository
public class CourseDto {
	@Autowired
	private CourseRepository courseRepo;

	public List<Course> addAllCourses(List<Course> courses) {
		
		return courseRepo.saveAll(courses);
	}

}
