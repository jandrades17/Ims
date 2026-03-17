package edu.unimagdalena.Ims.repository;

import edu.unimagdalena.Ims.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    //cursos activos por instructor
    List<Course> findByInstructorIdAndActiveTrue(Long instructorId);

}
