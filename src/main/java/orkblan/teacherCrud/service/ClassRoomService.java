package orkblan.teacherCrud.service;


import org.springframework.stereotype.Service;
import orkblan.teacherCrud.dto.ClassRoomDTO;
import orkblan.teacherCrud.dto.TeacherDTO;
import orkblan.teacherCrud.model.ClassRoom;
import orkblan.teacherCrud.model.Teacher;
import orkblan.teacherCrud.repository.ClassRoomRepository;
import orkblan.teacherCrud.repository.TeacherRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClassRoomService {

    private final ClassRoomRepository classRoomRepository;
    private final TeacherRepository teacherRepository;

    public ClassRoomService(ClassRoomRepository classRoomRepository, TeacherRepository teacherRepository) {
        this.classRoomRepository = classRoomRepository;
        this.teacherRepository = teacherRepository;
    }

    public ClassRoomDTO findClassRoomNumberById(Integer id) {
        ClassRoom classRoom = classRoomRepository.findById(id).orElseThrow(()->new RuntimeException("ClassRoon not found"));
        return toDto(classRoom);
    }

    public ClassRoom createClassRoom(ClassRoom classRoom){
        return classRoomRepository.save(classRoom);
    }

    public void deleteClassRoom(Integer id){
        classRoomRepository.deleteById(id);
    }

    public ClassRoom updateClassRoom(ClassRoom newClassRoom, int id){
        newClassRoom.setId(id);
        return classRoomRepository.save(newClassRoom);
    }

    public ClassRoom assignClassRoom(ClassRoom upClassRoom, Integer id){
        ClassRoom newClassroom = classRoomRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid ClassRoom Id : " + id));
        if (upClassRoom.getTeacher()!= null){
            newClassroom.setTeacher(upClassRoom.getTeacher());
            return classRoomRepository.save(newClassroom);
        };
        return classRoomRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid ClassRoom Id : " + id));
    }

    public List<ClassRoomDTO> findAllClassRoomNumber(){
//        List<ClassRoom> result = classRoomRepository.findAll();
//        List<ClassRoom> classRooms = new ArrayList<>();
//        classRooms.addAll(result);
//        return classRooms;
        List<ClassRoom> classRooms = classRoomRepository.findAll();
        return classRooms.stream().map(this::toDtoOne).collect(Collectors.toList());
    }

    // SANS DTO
    public List<ClassRoom> findClassroomByTeacher(Integer teacherId){
        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow(()->new IllegalArgumentException("teacher not found"));
        List<ClassRoom> result = classRoomRepository.findByTeacher(teacher);
        List<ClassRoom> listByTeacher = new ArrayList<>();
        listByTeacher.addAll(result);
        return listByTeacher;
    }

    // AVEC DTO
    public List<ClassRoomDTO> findClassroomByTeacherDTO(Integer teacherId) {
        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow(()->new IllegalArgumentException("Teacher not found : " + teacherId));
        List<ClassRoom> classrooms = classRoomRepository.findByTeacher(teacher);
       return classrooms.stream().map(this::toDto).collect(Collectors.toList());
    }

    // methode qui permet de convertir une classroom en classroomDTO
    private ClassRoomDTO toDto(ClassRoom classRoom){
        ClassRoomDTO dto = new ClassRoomDTO();
        dto.setNumber(classRoom.getNumber());

        TeacherDTO teacherDTO = new TeacherDTO();
        teacherDTO.setId(classRoom.getTeacher().getId());
        teacherDTO.setFirstname(classRoom.getTeacher().getFirstName());
        dto.setTeacher(teacherDTO);
        return dto;
    }

    private ClassRoomDTO toDtoOne(ClassRoom classRoom){
        ClassRoomDTO dto = new ClassRoomDTO();
        dto.setNumber(classRoom.getNumber());
        return dto;
    }
}
