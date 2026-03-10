package com.codingshuttle.collegemanagementsystem.controller;

import com.codingshuttle.collegemanagementsystem.entity.Professor;
import com.codingshuttle.collegemanagementsystem.entity.Student;
import com.codingshuttle.collegemanagementsystem.entity.Subject;
import com.codingshuttle.collegemanagementsystem.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/college")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student){
        return collegeService.createStudent(student);
    }

    @PostMapping("/professors")
    public Professor createProfessor(@RequestBody Professor professor){
        return collegeService.createProfessor(professor);
    }

    @PostMapping("/subjects")
    public Subject createSubject(@RequestBody Subject subject){
        return collegeService.createSubject(subject);
    }

    @PutMapping("/students/{studentId}/subjects/{subjectId}")
    public Student assignSubjectToStudent(@PathVariable Long studentId, @PathVariable Long subjectId){
        return collegeService.assignSubjectToStudent(studentId, subjectId);
    }

    @PutMapping("/students/{studentId}/professors/{professorId}")
    public Student assignProfessorToStudent(
            @PathVariable Long studentId,
            @PathVariable Long professorId) {
        return collegeService.assignProfessorToStudent(studentId, professorId);
    }

}
