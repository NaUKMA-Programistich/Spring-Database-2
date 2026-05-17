package com.programistich.spring.repository

import com.programistich.spring.models.*
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.BeforeTest
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@SpringBootTest
class RepositoryTest {

    @Autowired  private lateinit var studentMongoRepository: StudentMongoRepository
    @Autowired  private lateinit var studentJPARepository: StudentJpaRepository
    @Autowired  private lateinit var courseJPARepository: CourseJpaRepository
    @Autowired  private lateinit var cardJPARepository: CardJpaRepository

    @BeforeTest
    fun setup() {
        val mathMongo = CourseMongo(
            id = 1,
            name = "Math",
        )
        val englishMongo = CourseMongo(
            id = 2,
            name = "English"
        )
        val biologyMongo =  CourseMongo(
            id = 3,
            name = "Biology"
        )

        val mathJpa = CourseJpa(
            id = 1,
            name = "Math",
        )
        val englishJpa = CourseJpa(
            id = 2,
            name = "English"
        )
        val biologyJpa = CourseJpa(
            id = 3,
            name = "Biology"
        )

        val cardJpa = CardJpa(
            id = 1,
            number = 123456789,
            cvv = 123
        )

        cardJPARepository.save(cardJpa)

        courseJPARepository.saveAll(listOf(mathJpa, englishJpa, biologyJpa))

        studentMongoRepository.saveAll(
            listOf(
                StudentMongo(
                    id = 1,
                    name = "John Doe",
                    courses = mutableListOf(mathMongo, englishMongo)
                ),
                StudentMongo(
                    id = 2,
                    name = "Jane Doe",
                    courses = mutableListOf(mathMongo, biologyMongo),
                    email = "dev@dev.com",
                    card = CardMongo(
                        id = 1,
                        number = 123456789,
                        cvv = 321
                    ),
                ),
                StudentMongo(
                    id = 3,
                    name = "John Smith",
                    courses = mutableListOf(mathMongo, biologyMongo, englishMongo),
                )
            )
        )

        studentJPARepository.saveAll(
            listOf(
                StudentJpa(
                    id = 1,
                    name = "John Doe",
                    courses = mutableListOf(mathJpa, englishJpa),
                ),
                StudentJpa(
                    id = 2,
                    name = "Jane Doe",
                    email = "dev@dev.com",
                    courses = mutableListOf(mathJpa, biologyJpa),
                    card = cardJpa,
                ),
                StudentJpa(
                    id = 3,
                    name = "John Smith",
                    courses = mutableListOf(mathJpa, englishJpa, biologyJpa),
                )
            )
        )
    }

    @Test fun `test by name`() {
        val students = studentMongoRepository.findByName("John Doe")
        assertNotNull(students)
        assertEquals(1, students.size)
        assertEquals("John Doe", students[0].name)

        val studentsJpa = studentJPARepository.selectByName("John Doe")
        assertNotNull(studentsJpa)
        assertEquals(1, studentsJpa.size)
        assertEquals("John Doe", studentsJpa[0].name)
    }

    @Test fun `test find by email and card number`() {
        val students = studentMongoRepository.findByEmailAndCardNumber("dev@dev.com", 123456789)
        assertNotNull(students)
        assertEquals(1, students.size)
        assertEquals("Jane Doe", students[0].name)
        assertEquals(123456789, students[0].card?.number)


        val studentsJpa = studentJPARepository.selectByEmailAndCardNumber("dev@dev.com", 123456789)
        assertNotNull(studentsJpa)
        assertEquals(1, studentsJpa.size)
        assertEquals("Jane Doe", studentsJpa[0].name)
        assertEquals(123456789, studentsJpa[0].card?.number)
    }

    @Test fun `test find by course name and student name`() {
        val students = studentMongoRepository.findByNameAndCourseName("John Doe", "English")
        assertNotNull(students)
        assertEquals(1, students.size)
        assertEquals("John Doe", students[0].name)

        val studentsJpa = studentJPARepository.selectByNameAndCourseName("John Doe", "English")
        assertNotNull(studentsJpa)
        assertEquals(1, studentsJpa.size)
        assertEquals("John Doe", studentsJpa[0].name)
    }
}