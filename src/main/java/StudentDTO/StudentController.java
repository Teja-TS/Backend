package StudentDTO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
	@RequestMapping("/student")
	public class StudentController {

	    @Autowired
	    private StudentService service;

	    @GetMapping("/get")
	    public List<StudentDTO> getAllStudents() {
	        return service.getStudents();
	    }
	    //RequestBody for post mapping

	    @PostMapping("/add")
	    public StudentDTO addStudent(@RequestBody StudentDTO dto) {
	        return service.addStudent(dto);
	    }
	    //RequestParam for post mapping

	    @PostMapping("/add1")
	    public StudentDTO addStudent1(@RequestParam int id,@RequestParam String name,@RequestParam int marks) {
	    	     return service.addStudent1(id,name,marks);
	    }

	}


