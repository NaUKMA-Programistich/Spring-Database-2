package com.programistich.spring.models

import jakarta.persistence.*
import org.springframework.data.mongodb.core.mapping.DBRef
import org.springframework.data.mongodb.core.mapping.Document
import org.springframework.data.annotation.Id as MongoId

@Entity
@Table(name = "courses")
data class CourseJpa(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    val id: Long = 0,

    @Column(name = "name", nullable = false)
    val name: String = "",

    @ManyToMany
    val students: MutableList<CourseJpa> = mutableListOf()
)


@Document("courses")
data class CourseMongo(
    @MongoId
    val id: Long = 0,
    val name: String = "",
    @DBRef
    val students: MutableList<CourseJpa> = mutableListOf()
)