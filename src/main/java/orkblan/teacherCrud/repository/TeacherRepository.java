package orkblan.teacherCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import orkblan.teacherCrud.model.Teacher;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}
