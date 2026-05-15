package com.example.conbd.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@Entity
@Table(name = "subject_catalog")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "hours", nullable = false)
    private Integer hours;

    @Column(name = "creator_user", nullable = false, length = 100)
    private String creatorUser;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @Column(name = "modification_user", length = 100)
    private String modificationUser;

    @Column(name = "modification_date")
    private LocalDateTime modificationDate;

    // Relación con el Profesor
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    // "En un salón se pueden enseñar varias materias"
    @ManyToOne
    @JoinColumn(name = "classroom_id")
    private Classroom classroom;
}