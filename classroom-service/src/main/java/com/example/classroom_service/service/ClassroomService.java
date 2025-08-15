
package com.example.classroom_service.service;

import com.example.classroom_service.model.Classroom;
import com.example.classroom_service.repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClassroomService {

    @Autowired
    private ClassroomRepository classroomRepository;

    public Classroom createClassroom(Classroom classroom) {
        return classroomRepository.save(classroom);
    }

    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    public Optional<Classroom> getClassroomById(Long id) {
        return classroomRepository.findById(id);
    }

    public Classroom updateClassroom(Long id, Classroom updated) {
        return classroomRepository.findById(id)
                .map(existing -> {
                    existing.setCourseId(updated.getCourseId());
                    existing.setTitle(updated.getTitle());
                    existing.setDescription(updated.getDescription());
                    existing.setStartTime(updated.getStartTime());
                    existing.setEndTime(updated.getEndTime());
                    return classroomRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Classroom not found with id " + id));
    }

    public void deleteClassroom(Long id) {
        classroomRepository.deleteById(id);
    }
}
