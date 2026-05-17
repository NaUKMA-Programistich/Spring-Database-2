package com.programistich.spring.models

import jakarta.persistence.*
import org.springframework.data.mongodb.core.mapping.Document
import org.springframework.data.annotation.Id as MongoId

@Entity
@Table(name = "cards")
data class CardJpa(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    val id: Long = 0,
    @Column(name = "number", nullable = false)
    val number: Long = 0,
    @Column(name = "cvv", nullable = false)
    val cvv: Long = 0
)


@Document("cards")
data class CardMongo(
    @MongoId
    val id: Long = 0,
    val number: Long = 0,
    val cvv: Long = 0
)
