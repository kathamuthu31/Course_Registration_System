package my.muthu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import my.muthu.Model.Course;
@Repository
public interface CourseRepo extends JpaRepository<Course,String> {

}
