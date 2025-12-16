package com.crud.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class View_Employees {

	public static void EmployeesList() {
		
		String q="Select * from employee";
		try (Connection con=Jdbc_Connection.connection();
				PreparedStatement ps=con.prepareStatement(q);
				ResultSet rs=ps.executeQuery();){
			

				while (rs.next()) {
					
					System.out.println("Employee ID: "+rs.getInt("emp_id")+" | "
							+"Employee Name: "+rs.getString("emp_name")+" | "
							+"Employee Email: "+rs.getString("emp_email")+" | "
							+"Employee City: "+rs.getString("emp_city")+" | "
							+"Employee Mobile_No: "+rs.getString("emp_mobile_No")+" | "
							+"Employee Gender: "+rs.getString("emp_gender")+" | "
							+"Employee Blood_Group: "+rs.getString("emp_blood_group")+" | "
							+"Employee Department: "+rs.getString("emp_dept")+" | "
							+"Employee Salary: "+rs.getString("emp_salary"));
				}
		} 
		catch (SQLException e) {
			System.out.println("Error On Found Employee Lists: "+e.getMessage());
		}
	}
	
	
	
	public static void searchId(int id) {
		
		String q="Select * from employee where emp_id=?";
		try(Connection con=Jdbc_Connection.connection();
			PreparedStatement ps=con.prepareStatement(q);) {
			ps.setInt(1, id);
			
			try(ResultSet rs=ps.executeQuery()){
				if (rs.next()) {
					
					System.out.println("Employee ID: "+rs.getInt("emp_id")+" | "
							+"Employee Name: "+rs.getString("emp_name")+" | "
							+"Employee Email: "+rs.getString("emp_email")+" | "
							+"Employee City: "+rs.getString("emp_city")+" | "
							+"Employee Mobile_No: "+rs.getString("emp_mobile_No")+" | "
							+"Employee Gender: "+rs.getString("emp_gender")+" | "
							+"Employee Blood_Group: "+rs.getString("emp_blood_group")+" | "
							+"Employee Department: "+rs.getString("emp_dept")+" | "
							+"Employee Salary: "+rs.getString("emp_salary"));
				}
				else {
					System.out.println("Not Found Employee ID.\n---------------\n");
				}
			}
		} 
		catch (SQLException e) {
			System.out.println("Error On Found Employee ID: "+e.getMessage());
		}
	}
}
