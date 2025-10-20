package orkblan.teacherCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import orkblan.teacherCrud.model.ClassRoom;
import orkblan.teacherCrud.model.Teacher;

import java.util.List;

public interface ClassRoomRepository extends JpaRepository<ClassRoom, Integer> {

    List<ClassRoom> findByTeacher(Teacher teacherId);
}
