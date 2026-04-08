package com.ShopIt.studentmanagement.Contoller;


import com.ShopIt.studentmanagement.Model.EntityStudent;
import com.ShopIt.studentmanagement.Service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private final StudentService studentService;

    //CONSTRUCTOR INJECTOR
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    public List<EntityStudent> getAll(){
        return StudentService.getAllEntityStudent;
    }

    //register students
    @PostMapping
    public EntityStudent registerStudent(@RequestBody EntityStudent student) {
       return studentService.registerStudent(student);
   }

   //GET ALL STUDENT
    @GetMapping
    public List<EntityStudent> getAllStudent() {
        return studentService.getAllStudent();
    }
// Update Marks
    @PutMapping("/{id}/marks")
   public EntityStudent updateMarks(
           @PathVariable Long id,
           @RequestParam double marks
    ) {
        return studentService.updateMarks(id, marks);
   }

    //assignCourse
    @PutMapping("/{id}/course") public EntityStudent assignCourse(
            @PathVariable Long id,
           @RequestParam String courseName
   ) {
        return studentService.assignCourse(id, courseName);
    }


   // DELETE
  @DeleteMapping("/{id}")
   public String deleteStudent(@PathVariable Long id) {
       studentService.deleteStudent(id);     return "student deleted successfully";
    }

}


