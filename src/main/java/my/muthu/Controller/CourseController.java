package my.muthu.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import my.muthu.Model.Course;
import my.muthu.Model.CourseRegistry;
import my.muthu.Service.CourseService;

@RestController
@CrossOrigin(origins = {
	    "http://127.0.0.1:5500",
	    "https://your-frontend.vercel.app"
	})
public class CourseController {
	@Autowired
	CourseService courseservice;
	@GetMapping("courses")
	public List<Course> avilableCourse(){
		return courseservice.avilableCourse();
		
	}
	@GetMapping("courses/enrolled")
	public List<CourseRegistry> entrolledStudents(){
		return courseservice.entrolledStudents();
	}
	@PostMapping("courses/register")
	public String enrollCources(@RequestParam("name") String name,@RequestParam("emailId") String emailId,
			@RequestParam("courseName") String courseName) {
		return courseservice.endrollCourses(name,emailId,courseName);
	}

}
