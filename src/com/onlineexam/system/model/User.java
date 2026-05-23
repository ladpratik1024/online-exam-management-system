package com.onlineexam.system.model;

import java.time.LocalDate;
import java.util.Scanner;

public class User {

	      private int userId ;
		  private String name;
		  private String password;
		  private LocalDate dob;
		  private String phoneno;
		  private String email;
		  private String gender;
		  private int roleid;
		 

		  public User(String name,String password,LocalDate dob,String phoneno,String email,
				  String gender,int roleid) {
			  this.name = name;
			  this.password = password;
			  this.dob = dob;
			  this.phoneno = phoneno;
			  this.email = email;
			  this.gender = gender;
			  this.roleid = roleid;
		  }

		  public int getUserId() {
			return userId;
		}

		  public String getName() {
			  return name;
		  }

		  public void setName(String name) {
			  this.name = name;
		  }

		  public String getPhoneno() {
			  return phoneno;
		  }

		  public void setPhoneno(String phoneno) {
			  this.phoneno = phoneno;
		  }

		  public String getEmail() {
			  return email;
		  }

		  public void setEmail(String email) {
			  this.email = email;
		  }

		  public String getGender() {
			  return gender;
		  }

		  public void setGender(String gender) {
			  this.gender = gender;
		  }

		  public int getRoleid() {
			  return roleid;
		  }

		  public void setRoleid(int roleid) {
			  this.roleid = roleid;
		  }

		  public LocalDate getDob() {
			  return dob;
		  }
		  
		  

		  public String getPassword() {
			return password;
		}

		  public void setPassword(String password) {
			  this.password = password;
		  }

		  public void setDob(LocalDate dob) {
			  this.dob = dob;
		  }

		  @Override
		  public String toString() {
			return "User [userId=" + userId + ", name=" + name + ", dob=" + dob + ", phoneno=" + phoneno + ", email="
					+ email + ", gender=" + gender + ", roleid=" + roleid + "]";
		  }
		  
}


