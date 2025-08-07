package com.rohan.project.Dao;

import com.rohan.project.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentDao extends JpaRepository<Student,Integer> {


}
