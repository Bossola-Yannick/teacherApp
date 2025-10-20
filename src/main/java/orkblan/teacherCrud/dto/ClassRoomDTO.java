package orkblan.teacherCrud.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import orkblan.teacherCrud.model.Teacher;


public class ClassRoomDTO {
    private String number;
    private TeacherDTO teacher;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public TeacherDTO getTeacher() {
        return teacher;
    }

    public void setTeacher(TeacherDTO teacher) {
        this.teacher = teacher;
    }
}
