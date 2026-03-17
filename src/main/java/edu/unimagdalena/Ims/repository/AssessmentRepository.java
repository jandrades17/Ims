package edu.unimagdalena.Ims.repository;

import edu.unimagdalena.Ims.entity.Assessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;

public interface AssessmentRepository extends JpaRepository<Assessment, Long> {

    //evaluaciones de un estudiante en un rango
    @Query("""
        SELECT a
        FROM Assessment a
        WHERE a.student.id = :studentId
        AND a.takenAt BETWEEN :start AND :end
        ORDER BY a.takenAt ASC
    """)
    List<Assessment> findAssessmentsByStudentAndDateRange(
            Long studentId,
            Instant start,
            Instant end
    );
}
