package com.example.conbd.repository;

import com.example.conbd.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IHoraRepository extends JpaRepository<Subject, Integer> {

    // Spring busca dentro de la entidad 'Classroom' el campo 'id'
     List<Subject> findByClassroom_Id(Integer classroomId);
}