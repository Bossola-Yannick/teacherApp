package orkblan.teacherCrud.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ClassRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    @Column(unique = true)
    private String number;
    @ManyToOne @JoinColumn(name="id_Teacher", nullable = true )
//    @JsonBackReference
    private Teacher teacher;
}
