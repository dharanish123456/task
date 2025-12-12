package com.course.enrollement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.course.enrollement.Entity.Course;
import com.course.enrollement.Response.Response;
import com.course.enrollement.UserDto.CourseDto;

@Service
public class CourseService {
@Autowired
private CourseDto courseDto;

public ResponseEntity<Response<List<Course>>> addAllCourses(List<Course> courses) {
	Response<List<Course>> r=new Response<List<Course>>();
	r.setCode(HttpStatus.ACCEPTED.value());
	r.setMessage("Course Added");
	r.setData(courseDto.addAllCourses(courses));
	return new ResponseEntity<Response<List<Course>>>(r,HttpStatus.ACCEPTED);
}

}
