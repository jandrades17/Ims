package edu.unimagdalena.Ims.repository;

import edu.unimagdalena.Ims.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {

    //lecciones por curso ordenadas
    List<Lesson> findByCourseIdOrderByOrderIndexAsc(Long courseId);
}
