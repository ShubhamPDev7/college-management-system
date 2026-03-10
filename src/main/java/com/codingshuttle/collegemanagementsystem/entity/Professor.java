package com.codingshuttle.collegemanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


import java.util.List;

@Entity
@Table(name = "professors")
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL)
    private List<Subject>  subjects = new java.util.ArrayList<>();

    @ManyToMany(mappedBy = "professors")
    @JsonIgnore
    private List<Student> students  = new java.util.ArrayList<>();

    public Professor() {

    }

    public List<Student> getStudents() {  return this.students; }
    public void setStudents(List<Student> students) { this.students = students; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<Subject> getSubjects() { return subjects; }
    public void setSubjects(List<Subject> subjects) { this.subjects = subjects; }
}
