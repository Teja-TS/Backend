package net.teja.springboot_demo;

	import org.springframework.web.bind.annotation.RestController;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PostMapping;

@Service
	@RestController
	public class Teja {
		@GetMapping("/login")
	    public  String Hello() {
	    	     return "welcome to the spring boot tutorial This is teja-login page api";
	    }
		@PostMapping("/signup")
		public String Signup() {
			return "this is fun -- signup page -api";
		
			
		}
		@DeleteMapping("Reset")
		public String Reset() {
			return "this is not fun --changing the password api";
		}

	}

