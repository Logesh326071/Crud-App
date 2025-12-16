package com.crud.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Delete {
	
	public static void deleteEmployee(int id) {
		
		String q="delete from employee where emp_id=?";
		try (Connection con=Jdbc_Connection.connection();
			PreparedStatement ps=con.prepareStatement(q)){
			
			ps.setInt(1, id);
			int rowAffected=ps.executeUpdate();
			
			if(rowAffected>0) {
				System.out.println("Employee Deleted Successfully.....!\n---------------\n");
			}
			else {
				System.out.println("Employee ID Not Found.\n---------------\n");
			}		
			
				
		} 
		catch (SQLException e) {
			System.out.println("Employee Not deleted: "+e.getMessage());
		}
	}

}
