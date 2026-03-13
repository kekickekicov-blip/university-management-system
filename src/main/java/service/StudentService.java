package com.example.universitysystem.service;
import com.example.universitysystem.entity.Student;
import com.example.universitysystem.entity.Course;
import com.example.universitysystem.repository.CourseRepository;
import com.example.universitysystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.processing.Find;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public Student saveStudent(Student student) {

        if (student.getProfile() != null) {
            student.getProfile().setStudent(student);
        }

        return studentRepository.save(student);
    }

    public Student getStudent(Long id){
        return studentRepository.findById(id).orElseThrow();
    }
    public Student assignCourse (Long studentId,Long courseId){
        Student student = studentRepository.findById(studentId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        student.getCourses().add(course);
        course.getStudents().add(student);

        studentRepository.save(student);

        return student;
    }
}
