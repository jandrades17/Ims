package edu.unimagdalena.Ims.repository;

import edu.unimagdalena.Ims.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorRepository extends JpaRepository <Instructor, Long> {

}
