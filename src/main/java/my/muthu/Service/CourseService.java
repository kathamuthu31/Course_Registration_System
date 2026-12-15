package my.muthu.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import my.muthu.Model.Course;
import my.muthu.Model.CourseRegistry;
import my.muthu.Repository.CourseRegistryRepo;
import my.muthu.Repository.CourseRepo;
import java.util.ArrayList;
import java.util.Arrays;

@Service
public class CourseService {


	List<Course> course=new ArrayList<>(Arrays.asList(new Course(1,"Web Development","Sundar Pichai",12),
			new Course(2,"App Development","Elon Musk",11),new Course(3,"Data Science","Arvind Krishna",4),
													  new Course(4,"Java Programming","James Gosling",12)));
	
	
	@Autowired
	CourseRepo courseRepo;
	@Autowired
	CourseRegistryRepo courseRegistryRepo;

	public List<Course> avilableCourse() {
		// TODO Auto-generated method stub
		return course;
	}

	public List<CourseRegistry> entrolledStudents() {
		// TODO Auto-generated method stub
		return courseRegistryRepo.findAll();
	}

	public String endrollCourses(String name, String emailId, String courseName) {
		CourseRegistry courseRegistry=new CourseRegistry(name,emailId,courseName);
		courseRegistryRepo.save(courseRegistry);
		return "Congratulations! "+name+" Enrollment Successful for "+courseName;
	}
	

}
