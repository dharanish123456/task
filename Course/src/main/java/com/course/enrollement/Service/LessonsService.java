package com.course.enrollement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.course.enrollement.Entity.Lesson;
import com.course.enrollement.Response.Response;
import com.course.enrollement.UserDto.LessonsDto;

@Service
public class LessonsService {
@Autowired
private LessonsDto lessonsDto;

public ResponseEntity<Response<String>> lessonsComplete(Integer cID,Integer lID){
	Response<String>r= new Response<String>();
r.setCode(HttpStatus.ACCEPTED.value());
r.setMessage("Complete");
r.setData(lessonsDto.lessonsDto(cID,lID));
return new ResponseEntity<Response<String>>(r,HttpStatus.ACCEPTED);
}

public ResponseEntity<Response<Lesson>> addAllLesson(Lesson lessons) {
	Response<Lesson> r=new Response<Lesson>();
	r.setCode(HttpStatus.ACCEPTED.value());
	r.setMessage("Lessons Added");
	r.setData(lessonsDto.addAllLesson(lessons));
	return new ResponseEntity<Response<Lesson>>(r,HttpStatus.ACCEPTED);
	
}

}
