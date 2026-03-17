package edu.unimagdalena.Ims.repository;

import edu.unimagdalena.Ims.entity.Course;
import edu.unimagdalena.Ims.entity.Enrollment;
import edu.unimagdalena.Ims.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    //cursos por estudiante
    @Query("""
        SELECT e.course
        FROM Enrollment e
        JOIN e.student s
        WHERE s.id = :studentId
    """)
    List<Course> findCoursesByStudentId(Long studentId);

    //Estudiantes por curso
    @Query("""
        SELECT e.student
        FROM Enrollment e
        WHERE e.course.id = :courseId
    """)
    List<Student> findStudentsByCourseId(Long courseId);
}

