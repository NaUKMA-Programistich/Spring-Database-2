package com.programistich.spring.repository

import com.programistich.spring.models.CardJpa
import com.programistich.spring.models.CourseJpa
import com.programistich.spring.models.StudentJpa
import com.programistich.spring.models.StudentMongo
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.mongodb.repository.Aggregation
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Component
import org.springframework.stereotype.Repository

@Repository interface StudentMongoRepository: MongoRepository<StudentMongo, Long> {
    @Aggregation(value = ["{ \$match: { 'name': ?0 } }"])
    fun findByName(name: String): List<StudentMongo>

    @Aggregation(value = ["{ \$match: { 'email': ?0, 'card.number': ?1 } }"])
    fun findByEmailAndCardNumber(email: String, cardNumber: Int): List<StudentJpa>

    @Aggregation(value = ["{ \$match: { 'name': { \$regex : ?0, \$options: 'i' } } }, { \$unwind: '\$courses' }, { \$match: { 'courses.name': { \$in: ?1 } } }"])
    fun findByNameAndCourseName(name: String, courseNames: String): List<StudentMongo>
}
@Repository interface StudentJpaRepository: JpaRepository<StudentJpa, Long> {
    @Query("SELECT s FROM StudentJpa s WHERE s.name = ?1")
    fun selectByName(name: String): List<StudentJpa>

    @Query("SELECT s FROM StudentJpa s WHERE s.email = ?1 AND s.card.number = ?2")
    fun selectByEmailAndCardNumber(email: String, cardNumber: Int): List<StudentJpa>

    @Query("SELECT s FROM StudentJpa s INNER JOIN s.courses c WHERE s.name = ?1 AND c.name = ?2")
    fun selectByNameAndCourseName(name: String, courseName: String): List<StudentJpa>
}

@Repository interface CourseJpaRepository: JpaRepository<CourseJpa, Long>
@Repository interface CardJpaRepository: JpaRepository<CardJpa, Long>
