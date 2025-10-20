package orkblan.teacherCrud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import orkblan.teacherCrud.dto.TeacherDTO;
import orkblan.teacherCrud.model.Teacher;
import orkblan.teacherCrud.repository.TeacherRepository;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("TeacherService")
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

//    public TeacherService(TeacherRepository teacherRepository) {
//        this.teacherRepository = teacherRepository;
//    }

    public Teacher createTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public Teacher findTeacherById(Integer id) {
        return teacherRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Teacher Id" + id));
    }

    public List<TeacherDTO> findAllTeacher() {
        List<Teacher> teachers = teacherRepository.findAll();
//        List<Teacher> result = new ArrayList<>();
//        result.addAll(teachers);
//        return result;
        return teachers.stream().map(this::toDto).collect(Collectors.toList());
    }


    public void deleteTeacher(Integer id) {
        teacherRepository.deleteById(id);
    }

    public Teacher updateTeacherById(Teacher upTeacher, Integer id) {
        Teacher teacherTemp = teacherRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Teacher Id" + id));

        if (upTeacher.getFirstName() != null) {
            teacherTemp.setFirstName(upTeacher.getFirstName());
        }
        if (upTeacher.getLastName()!=null){
            teacherTemp.setLastName(upTeacher.getLastName());
        }
        if (upTeacher.getEmail()!=null){
            teacherTemp.setEmail(upTeacher.getEmail());
        }
        return teacherRepository.save(teacherTemp);
    }

    public TeacherDTO findTeacherByIdDTO(Integer id) {
        Teacher teacher = teacherRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Teacher not found : " + id));
        return toDto(teacher);
    }

    private TeacherDTO toDto(Teacher teacher){
        TeacherDTO dto = new TeacherDTO();
        dto.setId(teacher.getId());
        dto.setFirstname(teacher.getFirstName());
        dto.setClassroom(teacher.getClassRoom());
        return dto;
    }
}
