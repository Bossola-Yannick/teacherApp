package orkblan.teacherCrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import orkblan.teacherCrud.dto.ClassRoomDTO;
import orkblan.teacherCrud.model.ClassRoom;
import orkblan.teacherCrud.model.Teacher;
import orkblan.teacherCrud.service.ClassRoomService;

import java.util.List;

@RestController
@RequestMapping("classroom")
public class ClassRoomController {

    @Autowired
    ClassRoomService classRoomService;

    @PostMapping("/add")
    public ClassRoom createClassRoom(@RequestBody ClassRoom classRoom){
        return classRoomService.createClassRoom(classRoom);
    }
    @GetMapping
    public ClassRoomDTO getClassRoomById(@RequestParam(name = "id") int id){
        return classRoomService.findClassRoomNumberById(id);
    };

    @GetMapping("/getallclassroom")
    public ResponseEntity<List<ClassRoomDTO>> getAllClassRoom(){
        List<ClassRoomDTO> allClassRoom = classRoomService.findAllClassRoomNumber();
        return ResponseEntity.ok(allClassRoom);
    }

    @PutMapping
    public ClassRoom updateClassroom(@RequestParam(name = "id") int id, @RequestBody ClassRoom classRoom ){
        return classRoomService.updateClassRoom(classRoom, id);
    }

    @DeleteMapping
    public void deleteClassRoom(@RequestParam(name = "id") int id){
        classRoomService.deleteClassRoom(id);
    }

    @GetMapping("/getclassroombyteacher")
    public ResponseEntity<List<ClassRoomDTO>> getAllClassByTeacher(@RequestParam(name = "teacher") Integer teacherId){
        List<ClassRoomDTO> classroom = classRoomService.findClassroomByTeacherDTO(teacherId);
        return ResponseEntity.ok(classroom);
    }
//    public List<ClassRoom> getClassRoomByTeacher(@RequestParam(name = "teacher") Integer teacherId){
//        return classRoomService.findClassroomByTeacher(teacherId);
//    }



    @PutMapping("/assignclassroom")
    public ClassRoom assignClassRoom(@RequestParam(name = "id") Integer idClassroom, @RequestBody ClassRoom upClassRoom){
        return classRoomService.assignClassRoom(upClassRoom, idClassroom);
    }

}
