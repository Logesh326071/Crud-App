package com.crud.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Update {
	
	public static void updateEmployee(int id,String name,String email,String city,String mobile_No,String gender,String blood_Group,String dept,double salary) {
		String q="update employee set emp_name=?,emp_email=?,emp_city=?,emp_mobile_No=?,emp_gender=?,emp_blood_Group=?,emp_dept=?,emp_salary=? where emp_id=?";
		
		try(Connection con=Jdbc_Connection.connection();
			PreparedStatement ps=con.prepareStatement(q)) {
			
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, city);
			ps.setString(4, mobile_No);
			ps.setString(5, gender);
			ps.setString(6, blood_Group);
			ps.setString(7, dept);
			ps.setDouble(8, salary);
			ps.setInt(9, id);
			
			int rowAffected=ps.executeUpdate();
			
			if(rowAffected>0) {
				System.out.println("Employee Updated Successfully.....!\n---------------\n");
			}
			else {
				System.out.println("Employee ID Not Found.\n---------------\n");
			}
				
		} 
		catch (SQLException e) {
			System.out.println("Error Updating Employee: "+e.getMessage());
		}
	}

}
