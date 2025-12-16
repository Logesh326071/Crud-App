package com.crud.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Create {
	
	public static void createEmployee(String name,String email,String city,String mobile_No,String gender,String blood_Group,String dept,double salary) {
		String q="insert into employee(emp_name, emp_email, emp_city, emp_mobile_No, emp_gender, emp_blood_Group, emp_dept, emp_salary) values(?,?,?,?,?,?,?,?)";
		
		try (Connection con=Jdbc_Connection.connection();
			PreparedStatement ps=con.prepareStatement(q)){
			
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, city);
			ps.setString(4, mobile_No);
			ps.setString(5, gender);
			ps.setString(6, blood_Group);
			ps.setString(7, dept);
			ps.setDouble(8, salary);
			
			int rowAffected=ps.executeUpdate();
			
			if(rowAffected>0) {
				System.out.println("Employee Added Successfully.....!\n---------------\n");
			}
			else {
				System.out.println("Employee Not Added.\n---------------\n");
			}
			
		} 
		catch (SQLException e) {
			System.out.println("Error Adding Employee: "+e.getMessage());
		}
	}

}
