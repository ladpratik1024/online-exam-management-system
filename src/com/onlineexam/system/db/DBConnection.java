package com.onlineexam.system.db;

/*requires permission in module-info.java other wise give red line 
 * the type java.sql.Connection is not accessible */
import java.sql.Connection;//interface
import java.sql.DriverManager;// class
import java.sql.SQLException;// class

public class DBConnection {
	
	public static Connection getConnection() {
		Connection con = null;
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost::3306/online_exam_systemz",
					"Pratik","2048bytes&bits");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}

}
