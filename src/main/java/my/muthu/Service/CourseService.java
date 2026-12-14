package my.muthu.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import my.muthu.Model.Course;
import my.muthu.Model.CourseRegistry;
import my.muthu.Repository.CourseRegistryRepo;
import my.muthu.Repository.CourseRepo;

@Service
public class CourseService {
	
	@Autowired
	CourseRepo courseRepo;
	@Autowired
	CourseRegistryRepo courseRegistryRepo;

	public List<Course> avilableCourse() {
		// TODO Auto-generated method stub
		return courseRepo.findAll();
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
