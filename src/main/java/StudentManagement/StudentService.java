package StudentManagement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/student")
public class StudentService {

    private List<StudentController> studentList = new ArrayList<>();
    public StudentService() {
    	   StudentController s1 = new StudentController();
    	   s1.setId(22184);
    	   s1.setAge(22);
    	   s1.setName("Madhukar");
    	   s1.setMarks(100);
    	   studentList.add(s1);
    	   StudentController s2 = new StudentController();
       s2.setId(22216);
    	   s2.setAge(21);
    	   s2.setName("Teja");
    	   s2.setMarks(95);
    	   studentList.add(s2);
    	   
    }

    @PostMapping("/")
    public String addStudent(@RequestBody StudentController student) {
        studentList.add(student);
        return "Student added successfully!";
    }

    @GetMapping()
    public List<StudentController> getAllStudents() {
        return studentList;
    	
    }
    @GetMapping("/name")
   
    	 public List<String> getAllStudentNames() {
    	        List<String> names = new ArrayList<>();

    	        // 👇 Normal for loop to fetch only names
    	        for (StudentController s : studentList) {
    	            names.add(s.getName());
    	        }

    	        return names; // Return only list of names
    }
    @GetMapping("/mark")
    public List<Integer> getAllStudentMarks(){
    	  List<Integer> marks1 = new ArrayList<>();
    	  for(StudentController s1: studentList) {
    		  marks1.add(s1.getMarks());
    	  }
    	  return marks1;
    }
    @PutMapping("/{name}")
    public String ModifyStudent(@PathVariable String name, @RequestBody StudentController UpdatedStudent1) {
    	     for(StudentController s1 :studentList) {
    	            if (s1.getName().equalsIgnoreCase(name)) {

    	    	    	   s1.setAge(UpdatedStudent1.getAge());
    	    	    	   s1.setMarks(UpdatedStudent1.getMarks());
    	    	    	 
    	    	    }else {
    	    	    	     System.out.println("student name "+name+ "not found");
    	    	    }
    	       }
    	     return"updated successfully";
    }
    @PutMapping("/update")
     public String ModifyStudent1(@RequestParam int id,@RequestBody StudentController UpdatedStudent) {
    	    for(StudentController s2:studentList) {
    	    	      if(s2.getId() == id) {
    	    	    	       s2.setAge(UpdatedStudent.getAge());
    	    	    	       s2.setMarks(UpdatedStudent.getMarks());
    	    	    	       s2.setName(UpdatedStudent.getName());
    	    	    	      
    	    	      }else {
    	    	    	  System.out.println("the id no"+id+ " not found");
    	    	      }
    	    	    
    	    	      
    	    }
			return "successfully updated";
    }
@DeleteMapping("/{name}")
    public String deleteByName(@PathVariable String name) {
        for (int i = 0; i < studentList.size(); i++) {
            StudentController s = studentList.get(i);

            // Check name matches
            if (s.getName().equalsIgnoreCase(name)) {
                studentList.remove(i); // remove that student
                return "Deleted " + name + " successfully!";
            }
        }
        return "Student with name " + name + " not found!";
       }
    }
    
    
