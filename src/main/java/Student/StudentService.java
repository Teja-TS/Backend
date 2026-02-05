package Student;

import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
   public List<StudentEntity> studentList = new ArrayList<>();
   public StudentService() {
	   StudentEntity s1 = new StudentEntity();
	   s1.setId(22216);
	   
	   s1.setName("varun");
	   s1.setMarks(55);

   
   studentList.add(s1);
   }
   // Getmapping
   public List<StudentEntity> getStudents(){
	   return studentList;
   }
   //PostMapping
   public StudentEntity addStudent(StudentEntity student) {
	   studentList.add(student);
	   return student;
   }
}
