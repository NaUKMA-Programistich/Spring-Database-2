package com.programistich.spring

import com.programistich.spring.repository.StudentMongoRepository
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories

@SpringBootApplication
@EnableMongoRepositories
class Practice1Application(
    private val studentMongoRepository: StudentMongoRepository
)

fun main(args: Array<String>) {
    runApplication<Practice1Application>(*args)
}
