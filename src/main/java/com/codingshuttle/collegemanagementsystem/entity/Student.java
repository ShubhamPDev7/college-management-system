package com.codingshuttle.collegemanagementsystem.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "admission_record_id", referencedColumnName = "id")
    private AdmissionRecord admissionRecord;

    @ManyToMany
    @JoinTable(
            name = "student_professor_mapping",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "professor_id")
    )
    private List<Professor> professors = new java.util.ArrayList<>();


    @ManyToMany
    @JoinTable(
            name = "student_subject_mapping",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects = new java.util.ArrayList<>();

    public Student() {

    }

    public List<Professor> getProfessors() { return this.professors; }
    public void setProfessors(List<Professor> professors) { this.professors = professors; }

    public List<Subject> getSubjects() { return this.subjects; }
    public void setSubjects(List<Subject> subjects) { this.subjects = subjects; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public AdmissionRecord getAdmissionRecord() { return admissionRecord; }

    public void setAdmissionRecord(AdmissionRecord admissionRecord) {
        this.admissionRecord = admissionRecord;

        if(admissionRecord != null) {
            admissionRecord.setStudent(this);
        }
    }

}
