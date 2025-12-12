package com.course.enrollement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.enrollement.Entity.Users;
import com.course.enrollement.Response.Response;
import com.course.enrollement.Service.UserService;

@RequestMapping("/courses")
@RestController
public class UserController {
	@Autowired
	private UserService userService;
	  @PostMapping("/{courseId}/users/{userId}/enroll")
	    public ResponseEntity<Response<String>> enrollUser(
	            @PathVariable("courseId") Integer courseId,
	            @PathVariable("userId") Integer userId) {
	        return userService.enrollUser(courseId, userId);
	    }

	@GetMapping("users/{userID}/courses/{courseID}/progress")
		public ResponseEntity<Response<String>> getCourseProgress(@PathVariable Integer userID,@PathVariable Integer courseID){
			return userService.getCourseProgress(userID,courseID);
		}
	@PostMapping("/adduser")
	public ResponseEntity<Response<List<Users>>> addAllUser(@RequestBody List<Users> users){
		return userService.addAllUsers(users);
		
	}
	}


	

