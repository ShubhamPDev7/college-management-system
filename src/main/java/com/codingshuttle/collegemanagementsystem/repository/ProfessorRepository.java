package com.codingshuttle.collegemanagementsystem.repository;

import com.codingshuttle.collegemanagementsystem.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor,Long> {

}
