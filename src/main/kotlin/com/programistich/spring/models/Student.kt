package com.programistich.spring.models

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.springframework.data.mongodb.core.mapping.DBRef
import org.springframework.data.mongodb.core.mapping.Document
import org.springframework.data.annotation.Id as MongoId

@Entity
@Table(name = "students")
data class StudentJpa(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    val id: Long = 0,

    @Column(name = "name", nullable = false)
    val name: String = "",

    @Column(name = "email", nullable = false)
    val email: String = "",

    @ManyToOne
    val card: CardJpa? = null,

    @ManyToMany
    val courses: MutableList<CourseJpa> = mutableListOf()
)

@Document("students")
data class StudentMongo(
    @MongoId
    val id: Long = 0,
    val name: String = "",
    val email: String = "",
    val card: CardMongo? = null,
    @DBRef
    val courses: MutableList<CourseMongo> = mutableListOf()
)