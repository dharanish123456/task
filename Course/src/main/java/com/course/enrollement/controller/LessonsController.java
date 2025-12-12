package com.course.enrollement.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.enrollement.Response.Response;
import com.course.enrollement.Service.LessonsService;

@RequestMapping("/courses")
@RestController
public class LessonsController {

    @Autowired
    private LessonsService lessonsService;

    @PostMapping("/{courseId}/lessons/{lessonId}/complete")
    public ResponseEntity<Response<String>> lessonsComplete(
            @PathVariable("courseId") Integer courseId,
            @PathVariable("lessonId") Integer lessonId) {
        return lessonsService.lessonsComplete(courseId, lessonId);
    }

  
}
