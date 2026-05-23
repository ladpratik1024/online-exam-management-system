package com.onlineexam.system.dao;

import java.sql.SQLException;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import com.onlineexam.system.db.DBConnection;
import com.onlineexam.system.model.User;

public class UserDAO {

	public void addUser(User user) {
		try {
			Connection con = DBConnection.getConnection();
			String query = "insert into user(username,userpass,dob,usermob,useremail,usergen,roleid) values(?,?,?,?,?,?,?)";
					
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, user.getName());
			ps.setString(2, user.getPassword());
			ps.setDate(3, Date.valueOf(user.getDob()));
			ps.setString(4, user.getPhoneno());
			ps.setString(5, user.getEmail());
			ps.setString(6, user.getGender());
			ps.setInt(7, user.getRoleid());
			
			int row = ps.executeUpdate();
			
			if(row > 0) {
				System.out.println("User added Successfully !");
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public boolean login(String input,String password) {
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "Select * from user where (useremail= ? or username= ?) and userpass= ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, input);
			ps.setString(2, input);
			ps.setString(3, password);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
}
