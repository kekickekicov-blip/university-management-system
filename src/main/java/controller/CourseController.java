package com.example.universitysystem.controller;

import com.example.universitysystem.entity.Course;
import com.example.universitysystem.entity.Lesson;
import com.example.universitysystem.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseRepository courseRepository;

    @PostMapping
    public Course createCourse(@RequestBody Course course){
        return courseRepository.save(course);
    }

    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id){
        return courseRepository.findById(id).orElseThrow();
    }

    @PostMapping("/{courseId}/lessons")
    public Course addLesson(
            @PathVariable Long courseId,
            @RequestBody Lesson lesson){

        Course course = courseRepository.findById(courseId).orElseThrow();

        lesson.setCourse(course);
        course.getLessons().add(lesson);

        return courseRepository.save(course);
    }
}
