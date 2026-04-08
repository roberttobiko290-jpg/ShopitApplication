package com.ShopIt.studentmanagement.Service;

import com.ShopIt.studentmanagement.Model.EntityStudent;
import com.ShopIt.studentmanagement.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    public static List<EntityStudent> getAllEntityStudent;
    private StudentRepository studentRepository;
@Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<EntityStudent> getAllEntityStudents() {
        return EntityStudent.findAll();
    }

    //
//
//
    private final List<EntityStudent> students = new ArrayList<>();
    private long nextId = 1L;

  public EntityStudent registerStudent(EntityStudent student) {
      student.setId(nextId++);
       students.add(student);
       return student;
   }



        //updateMarks
   public EntityStudent updateMarks(Long id, double marks) {
        for (EntityStudent student : students) {
               if (student.getId() == id) {
                 student.setMarks(marks);
                 return student;
               }
           }
          return null;
      }

  public List<EntityStudent> getAllStudent() {
       return students;
    }

 public EntityStudent assignCourse(Long id, String courseName) {
          for (EntityStudent student : students) {
               if (student.getId()==id) {
                  int course = student.course;
                   return student;
              }           }
            return null;
   }
////Delete Student
public void deleteStudent(Long id) {
    students.removeIf(student -> student.getId()==id);
}
       }
