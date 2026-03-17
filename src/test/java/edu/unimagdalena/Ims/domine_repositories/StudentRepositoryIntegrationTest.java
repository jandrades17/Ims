package edu.unimagdalena.Ims.domine_repositories;

import edu.unimagdalena.Ims.entity.Student;
import edu.unimagdalena.Ims.repository.StudentRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
public class StudentRepositoryIntegrationTest {

    @Autowired
    private StudentRepository studentRepository;

    @Container
    static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:15")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {

        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Test
    void shouldCreateStudent() {

        Student student = new Student();
        student.setEmail("juan@test.com");
        student.setFullname("Juan Perez");

        Student saved = studentRepository.save(student);

        assertNotNull(saved.getId());
    }

    @Test
    void shouldFindStudentById() {

        Student student = new Student();
        student.setEmail("test@mail.com");
        student.setFullname("Test User");

        Student saved = studentRepository.save(student);

        Optional<Student> found =
                studentRepository.findById(saved.getId());

        assertTrue(found.isPresent());
    }

    @Test
    void shouldUpdateStudent() {

        Student student = new Student();
        student.setEmail("update@mail.com");
        student.setFullname("Old Name");

        Student saved = studentRepository.save(student);

        saved.setFullname("New Name");

        studentRepository.save(saved);

        Student updated =
                studentRepository.findById(saved.getId()).get();

        assertEquals("New Name", updated.getFullname());
    }

    @Test
    void shouldDeleteStudent() {

        Student student = new Student();
        student.setEmail("delete@test.com");
        student.setFullname("Delete User");

        Student saved = studentRepository.save(student);

        studentRepository.delete(saved);

        Optional<Student> found =
                studentRepository.findById(saved.getId());

        assertFalse(found.isPresent());
    }
}