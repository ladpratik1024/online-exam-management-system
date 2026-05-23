package com.onlineexam.system.model;

public class Exam {

	private int examid; //auto increment in database
	private String examname;
	private int exam_duration;
	private int total_marks;
	private int created_by;
	
	public Exam(String name,int exam_duration,int total_marks,int created_by) {
		this.examname = name;
		this.exam_duration = exam_duration;
		this.total_marks = total_marks;
		this.created_by = created_by;
	}
	
	public int getExamId() {
		return examid;
	}
	
	public String getName() {
		return examname;
	}
	
	public void setName(String name) {
		this.examname = name;
	}
	
	public int getExam_Duration() {
		return exam_duration;
	}
	
	public void setExam_Duration(int exam_duration) {
		this.exam_duration = exam_duration;
	}
	
	public int grtTotal_Marks() {
		return total_marks;
	}
	
	public void setTotal_Marks(int total_marks) {
		this.total_marks = total_marks;
	}
	
	public int getCreated_by () {
		return created_by;
	}
	
	public void setCreated_by(int created_by) {
		this.created_by = created_by;
	}
	
	
	@Override
	
	public String toString() {
		return "Exam [examId= " + examid + ", examName= " + examname + ", exam_duration= "
				+ exam_duration + ", total_marks= " + total_marks + ", created by= " + created_by
				+ "]";
	}
	
	
}
