package StudentDTO;

import jakarta.validation.constraints.Positive;

public class StudentEntity {
  @Positive(message = "hello")
   private int id;
   private String name;
   private int marks;
   private String password;
   public int getId() {
	return id;
   }
   public void setId(int id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public int getMarks() {
	return marks;
   }
   public void setMarks(int marks) {
	this.marks = marks;
   }
   public String getPassword() {
	return password;
   }
   public void setPassword(String password) {
	this.password = password;
   }
}
