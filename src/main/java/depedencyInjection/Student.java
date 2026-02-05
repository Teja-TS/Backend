package depedencyInjection;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Autowired
	
     private Course course;
     public void display() {
    	   System.out.println("this is i learnt" +course.course());
    		
     }
}
