package com.course.enrollement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.course.enrollement.Entity.Users;
import com.course.enrollement.Response.Response;
import com.course.enrollement.UserDto.UserDto;

@Service
public class UserService {
@Autowired
private UserDto userDto;

public ResponseEntity<Response<String>> enrollUser(Integer courseId,Integer userId){
	Response<String> r=new Response<String>();
	r.setCode(HttpStatus.ACCEPTED.value());
	r.setMessage("Enrolled");
	r.setData(userDto.enrollUser(courseId,userId));
	return new ResponseEntity<Response<String>>(r,HttpStatus.ACCEPTED);
}

public ResponseEntity<Response<String>> getCourseProgress(Integer userID, Integer courseID) {
	Response<String> r=new Response<String>();
	r.setCode(HttpStatus.ACCEPTED.value());
	r.setMessage("Found");
	r.setData(userDto.getCourseProgress(userID,courseID));
	return new ResponseEntity<Response<String>>(r,HttpStatus.ACCEPTED);
}

public ResponseEntity<Response<List<Users>>> addAllUsers(List<Users> users) {
	Response<List<Users>> r= new Response<List<Users>>();
	r.setCode(HttpStatus.OK.value());
	r.setMessage("Added");
	r.setData(userDto.addAllUsers((users)));
	
	return new ResponseEntity<Response<List<Users>>>(r,HttpStatus.OK);
}
}
