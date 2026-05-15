package com.example.conbd.repository;

import com.example.conbd.entity.Subject;
import com.example.conbd.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISubjectRepository extends JpaRepository<Subject, Integer> {

    List<Subject> findByTeacher(Teacher teacher);
}
