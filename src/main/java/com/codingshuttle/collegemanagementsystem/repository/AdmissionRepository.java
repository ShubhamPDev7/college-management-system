package com.codingshuttle.collegemanagementsystem.repository;

import com.codingshuttle.collegemanagementsystem.entity.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdmissionRepository extends JpaRepository<AdmissionRecord,Long> {

}
