package com.example.assessment_service.controller;



import com.example.assessment_service.model.Assessment;
import com.example.assessment_service.service.AssessmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/assessments")
public class AppController {

	@Autowired
    private AssessmentService assessmentService;


    @PostMapping
    public Assessment create(@RequestBody Assessment assessment) {
        return assessmentService.createAssessment(assessment);
    }

    @GetMapping
    public List<Assessment> getAll() {
        return assessmentService.getAllAssessments();
    }

    @GetMapping("/{id}")
    public Optional<Assessment> getById(@PathVariable Long id) {
        return assessmentService.getAssessment(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        assessmentService.deleteAssessment(id);
    }
}
