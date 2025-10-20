package orkblan.teacherCrud.dto;

import lombok.Getter;
import lombok.Setter;
import orkblan.teacherCrud.model.ClassRoom;

import java.util.List;

@Getter
@Setter
public class TeacherDTO {
    private Integer id;
    private String firstname;
    private List<ClassRoom> classroom;


//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getFirstname() {
//        return firstname;
//    }
//
//    public void setFirstname(String firstname) {
//        this.firstname = firstname;
//    }
//
//    public List getClassroom() {
//        return classroom;
//    }
//
//    public void setClassroom(List classroom) {
//        this.classroom = classroom;
//    }
}
