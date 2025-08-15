package com.example.assessment_service.service;


import com.example.assessment_service.dto.Notification;
import com.example.assessment_service.feign.NotificationClient;
import com.example.assessment_service.model.Assessment;
import com.example.assessment_service.repository.AssessmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssessmentService {

	@Autowired
    private  AssessmentRepository assessmentRepository;
	
	@Autowired
    private  NotificationClient notificationClient;
	
	public Assessment createAssessment(Assessment assessment) {
        Assessment saved = assessmentRepository.save(assessment);

        // Send notification
        Notification notification = new Notification();
        notification.setUserId(saved.getUserId());
        notification.setCourseId(saved.getCourseId());
        notification.setMessage("New assessment created: " + saved.getTitle());

        notificationClient.createNotification(notification);

        return saved;
    }

    public AssessmentService(AssessmentRepository repository) {
        this.assessmentRepository = repository;
    }

   

    public List<Assessment> getAllAssessments() {
        return assessmentRepository.findAll();
    }

    public Optional<Assessment> getAssessment(Long id) {
        return assessmentRepository.findById(id);
    }

    public void deleteAssessment(Long id) {
        assessmentRepository.deleteById(id);
    }
}
