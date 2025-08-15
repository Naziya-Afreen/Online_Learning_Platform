package com.example.course_service.service;



import com.example.course_service.dto.ClassroomDTO;
import com.example.course_service.model.Course;
import com.example.course_service.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

	@Autowired
    private CourseRepository courseRepository;

    @Autowired
    private RestTemplate restTemplate;
    
    private static final String CLASSROOM_SERVICE_URL = "http://localhost:3333/classrooms";

    public Course createCourse(Course course) {
        Course savedCourse = courseRepository.save(course);

       
        ClassroomDTO classroomDTO = new ClassroomDTO();
        classroomDTO.setCourseId(savedCourse.getId());
        classroomDTO.setTitle(savedCourse.getTitle() + " - Classroom");
        classroomDTO.setDescription(savedCourse.getDescription());
        
        classroomDTO.setStartTime(java.time.LocalDateTime.now().plusDays(1));
        classroomDTO.setEndTime(java.time.LocalDateTime.now().plusDays(1).plusHours(2));

        // Call Classroom Service
        restTemplate.postForObject(CLASSROOM_SERVICE_URL, classroomDTO, ClassroomDTO.class);

        return savedCourse;
    }
    
 

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

   
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

  
    public Optional<Course> updateCourse(Long id, Course courseDetails) {
        return courseRepository.findById(id).map(course -> {
            course.setTitle(courseDetails.getTitle());
            course.setDescription(courseDetails.getDescription());
            return courseRepository.save(course);
        });
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
