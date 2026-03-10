package com.codingshuttle.collegemanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "professor_id", referencedColumnName = "id")
    private Professor professor;

    @ManyToMany(mappedBy = "subjects")
    @JsonIgnore
    private List<Student> students = new ArrayList<>();

    public Subject() {

    }

    public List<Student> getStudents() { return this.students; }
    public void setStudents(List<Student> students) { this.students = students; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public  Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }
}
