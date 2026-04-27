package com.coders.nextlearningplatform.dto;

public class StudentEnrollRequest {
	
	private Long studentId;
	private Long courseId;
	public Long getStudentId() {
		return studentId;
	}
	public void setStudentId(Long studentId) {
		this.studentId = studentId;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	public StudentEnrollRequest(Long studentId, Long courseId) {
		super();
		this.studentId = studentId;
		this.courseId = courseId;
	}
	public StudentEnrollRequest() {
		super();
	}
	
	

}
