package com.onlineexam.system.model;

public class Questions {

	private int que_id; //auto increment in database
	private int examid;
	private String question;
	private String opt1;
	private String opt2;
	private String opt3;
	private String opt4;
	private String answer;
	private int qMarks;
	
	public Questions(int que_id,int examid,String question,String opt1,String opt2,String opt3,
			String opt4,String answer,int qMarks) {
		this.que_id = que_id;
		this.examid = examid;
		this.question = question;
		this.opt1 = opt1;
		this.opt2 = opt2;
		this.opt3 = opt3;
		this.opt4 = opt4;
		this.answer = answer;
		this.qMarks = qMarks;
	}
	
	public int getQue_Id() {
		return que_id;
	}
	
	public int getExamId() {
		return examid;
	}
	
	public String getQuestion() {
		return question;
	}
	
	public void setQuestion(String question) {
		this.question = question;
	}
	
	public String getOpt1() {
		return opt1;
	}
	
	public void setOpt1(String opt1) {
		this.opt1 = opt1;
	}
	
	public String getOpt2() {
		return opt2;
	}
	
	public void setOp2(String opt2) {
		this.opt2 = opt2;
	}
	
	public String getOpt3() {
		return opt3;
	}
	
	public void setOpt3(String opt3) {
		this.opt3 = opt3;
	}
	
	public String getOpt4() {
		return opt4;
	}
	
	public void setOpt4(String opt4) {
		this.opt4 = opt4;
	}
	
	public String getAnswer() {
		return answer;
	}
	
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	
	public int getQMarks() {
		return qMarks;
	}
	
	public void setQMarks(int qMarks) {
		this.qMarks = qMarks;
	}
	
	@Override
	
	public String toString() {
		return "Question [Question Id= " + que_id + ", ExamId= " + examid + ", Question= " + question + ",Option1= "
				+ opt1 + ", Option2= " + opt2 + ", Option3= " + opt3 + ", Option4= "+ opt4
				+ ", Answer= " + answer + ", Marks= " + qMarks + "]";
	}
	
}
