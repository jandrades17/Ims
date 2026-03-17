package edu.unimagdalena.Ims.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor //Constructor con todos los atributos
@NoArgsConstructor //Constructor vacío
@Entity  //Le indica a Spring que esta clase va a mapearse a la base de datos como una tabla
public class Instructor {
    @Id //indica que atributo es la primary key
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false) //no admite nulo
    private String fullName;

    @Column(nullable = false)
    private String email;

    @OneToOne(mappedBy = "instructor")
    private InstructorProfile profile;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses = new ArrayList<>();

}


