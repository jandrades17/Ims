package edu.unimagdalena.Ims.repository;

import edu.unimagdalena.Ims.entity.Student;
import org.hibernate.query.criteria.JpaDerivedRoot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
