package com.codingshuttle.collegemanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "admission_records")
public class AdmissionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer fees;

    @OneToOne(mappedBy = "admissionRecord")
    @JsonIgnore
    private Student student;

    public AdmissionRecord() {

    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getFees() { return fees; }
    public void setFees(Integer fees) { this.fees = fees; }

    public Student getStudent()  { return student; }
    public void setStudent(Student student) {this.student = student;}
}
