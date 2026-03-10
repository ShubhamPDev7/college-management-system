package com.codingshuttle.collegemanagementsystem.service;

import com.codingshuttle.collegemanagementsystem.entity.Professor;
import com.codingshuttle.collegemanagementsystem.entity.Student;
import com.codingshuttle.collegemanagementsystem.entity.Subject;
import com.codingshuttle.collegemanagementsystem.repository.ProfessorRepository;
import com.codingshuttle.collegemanagementsystem.repository.StudentRepository;
import com.codingshuttle.collegemanagementsystem.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollegeService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Professor createProfessor(Professor professor) {
        return professorRepository.save(professor);
    }

    public Student assignProfessorToStudent(Long studentId, Long professorId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Professor professor = professorRepository.findById(professorId).orElse(null);

        if(student != null && professor != null) {
            student.getProfessors().add(professor);

            return studentRepository.save(student);
        }
        return null;
     }

     public Student assignSubjectToStudent(Long studentId, Long subjectId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Subject subject = subjectRepository.findById(subjectId).orElse(null);

        if(student != null && subject != null) {
            student.getSubjects().add(subject);
            return studentRepository.save(student);
        }
        return null;
     }

}
