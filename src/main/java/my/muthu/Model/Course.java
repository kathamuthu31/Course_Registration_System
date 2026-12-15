package my.muthu.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {
	@Id
	private Integer courseId;
	public Integer getCourseId() {
		return courseId;
	}
	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getTrainer() {
		return trainer;
	}
	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}
	public int getDurationInWeeks() {
		return durationInWeeks;
	}
	public void setDurationInWeeks(int durationInWeeks) {
		this.durationInWeeks = durationInWeeks;
	}
	public Course(Integer courseId, String courseName, String trainer, int durationInWeeks) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.trainer = trainer;
		this.durationInWeeks = durationInWeeks;
	}
	public Course(){
		
	}
	private String courseName;
	private String trainer;
	private int durationInWeeks;

}
