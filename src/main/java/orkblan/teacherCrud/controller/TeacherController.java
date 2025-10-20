package orkblan.teacherCrud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import orkblan.teacherCrud.dto.TeacherDTO;
import orkblan.teacherCrud.model.Teacher;
import orkblan.teacherCrud.service.TeacherService;

import java.util.List;

@RestController
@RequestMapping(path ="teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public ResponseEntity<TeacherDTO> getTeacherByIDDTO(@RequestParam(name = "id") Integer id){
        TeacherDTO teacher = teacherService.findTeacherByIdDTO(id);
        return ResponseEntity.ok(teacher);
    }
//    public Teacher getTeacherById(@RequestParam(name = "id") int id){
//        return teacherService.findTeacherById(id);
//    }

    @PostMapping("/add")
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return teacherService.createTeacher(teacher);
    }

    @GetMapping("/getAll")
    public List<TeacherDTO> getAllTeacher(){
        return teacherService.findAllTeacher();
    }

    @DeleteMapping
    public void deleteTeacherById(@RequestParam(name = "id")Integer id){
        teacherService.deleteTeacher(id);
    }

    @PatchMapping
    public Teacher updateTeacherById(@RequestParam(name = "id")Integer id , @RequestBody Teacher teacher){
        return teacherService.updateTeacherById(teacher, id);
    };



}
