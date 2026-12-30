package Utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	static Connection Con = null;

	public static Connection getConnection() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Con = DriverManager.getConnection("jdbc:mysql://localhost:3306/CropNest", "root", "manik");

			System.out.println("Database Connected Successfully!");

		} catch (Exception e) {
			System.out.println(e);
		}

		return Con;
	}
}
