package StudentDTO;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public List<StudentEntity> studentlist = new ArrayList<>();
    public StudentService() {
    	    StudentEntity se = new StudentEntity();
    	    se.setId(22216);
    	    se.setMarks(55);
    	    se.setName("Teja");
    	    se.setPassword("teja12");
    	    studentlist.add(se);
    }
    //RequestBody for post mapping
    public List<StudentDTO> getStudents() {
        List<StudentDTO> dtoList = new ArrayList<>();

        for(StudentEntity student : studentlist) {
            StudentDTO dto = new StudentDTO();
            dto.setId(student.getId());
            dto.setName(student.getName());
            dto.setMarks(student.getMarks());

            dtoList.add(dto);
        }
        return dtoList;
    }

    public StudentDTO addStudent(StudentDTO dto) {

        // convert DTO to Entity
        StudentEntity entity = new StudentEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setMarks(dto.getMarks());
        entity.setPassword("loki@12");

        studentlist.add(entity);

        return dto;
    }
    //RequestParam for post mapping
    public StudentDTO addStudent1(int id,String name,int marks) {

      
        StudentEntity se = new StudentEntity();
        se.setId(id);
        se.setName(name);
        se.setMarks(marks);
        se.setPassword("muki@12");

        studentlist.add(se);

        StudentDTO dto = new StudentDTO();
        dto.setId(id);
        dto.setName(name);
        dto.setMarks(marks);

        return dto;
    
    }
}
