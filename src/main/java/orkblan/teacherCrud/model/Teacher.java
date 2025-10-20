package orkblan.teacherCrud.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;
import jakarta.persistence.*;

import java.util.List;

@Data
@Entity
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Column(nullable = false)
    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;
    @OneToMany(targetEntity = ClassRoom.class, mappedBy = "teacher")
//    @JsonManagedReference
    private List<ClassRoom> classRoom;

}
