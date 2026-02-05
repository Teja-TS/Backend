package Student;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/student")
@CrossOrigin(origins = "http://localhost:5500")
public class StudentController {
   @Autowired
   StudentService service;
   @GetMapping("/get")
   public List<StudentEntity> getStudents(){
	   return service.getStudents();
   }
   @PostMapping("/add")
   public StudentEntity addStudent(
           @RequestParam int id,
           @RequestParam String name,
           @RequestParam int marks) {

       StudentEntity student = new StudentEntity();
       student.setId(id);
       student.setName(name);
       student.setMarks(marks);

       return service.addStudent(student);
   }

}
