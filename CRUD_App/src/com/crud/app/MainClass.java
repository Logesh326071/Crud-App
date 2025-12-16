package com.crud.app;

import java.util.Scanner;

public class MainClass {
	static int id;
	static String name;
	static String email;
	static String city;
	static String mobile_No;
	static String gender;
	static String blood_Group;
	static String dept;
	static double salary;
	
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		int choice;
		
		
		while (true) {
			System.out.println("\n======================================\n");
			System.out.println("      Employee Management System         ");
			System.out.println("\n======================================\n");
			System.out.println("1.Add New Employee");
			System.out.println("2.Update Existing Employee");
			System.out.println("3.Delete Employee");
			System.out.println("4.View All Employees List");
			System.out.println("5.Search Employee By ID");
			System.out.println("0.Exit");
			System.out.println("Enter Your Choice: ");
			
			choice=sc.nextInt();
			
			switch (choice) {
				case 1:
					System.out.println("\n-----Add New Employee-----\n");
					sc.nextLine();
					
					if(validateFields()) {
						Create.createEmployee(name,email,city,mobile_No,gender,blood_Group,dept,salary);
					}
					
					
					break;
					
					
					
				case 2:
					System.out.println("\n-----Update Employee-----\n");
					
					System.out.println("Enter Employee ID: ");
					id=sc.nextInt();
					
					sc.nextLine();
					
					if(validateFields()) {
						Update.updateEmployee(id,name,email,city,mobile_No,gender,blood_Group,dept,salary);
					}
					
					break;
					
					
					
				case 3:
					System.out.println("\n-----Delete Employee-----\n");
					
					System.out.println("Enter ID: ");
					id=sc.nextInt();
					sc.nextLine();
					Delete.deleteEmployee(id);
					break;
					
					
			
				case 4:
					System.out.println("\n-----View All Employees List-----\n");
					
					View_Employees.EmployeesList();
					break;
			
					
					
				case 5:
					System.out.println("\n-----Search Employee Using ID-----\n");
					
					System.out.println("Enter Employee ID: ");
					id=sc.nextInt();
					View_Employees.searchId(id);
					break;
			
					
					
				case 0:
					sc.close();
					System.out.println("Exiting Process.\n---------------\n");
					System.exit(0);
					break;
		
					
					
				default:
					System.out.println("Invalid Choice.\n---------------\n");
					break;
			}
		}
	}
	
	public static boolean validateFields() {
		System.out.println("Enter Employee Name: ");
		name=sc.nextLine();
		
		System.out.println("Enter Employee Email: ");
		email=sc.nextLine();
		
		System.out.println("Enter Employee City: ");
		city=sc.nextLine();
		
		System.out.println("Enter Employee Mobile Number: ");
		mobile_No=sc.nextLine();
		
		System.out.println("Enter Employee Gender: ");
		gender=sc.nextLine();
		
		System.out.println("Enter Employee blood_Group: ");
		blood_Group=sc.nextLine();
		
		System.out.println("Enter Employee Department: ");
		dept=sc.nextLine();
		
		System.out.println("Enter Employee Salary: ");
		salary=sc.nextDouble();
		
		sc.nextLine();
		
		if(name.trim().isEmpty()) {
			System.out.println("Name Cannot be Empty.\n");
		}
		else if(email.trim().isEmpty() || !email.contains("@")) {
			System.out.println("Invalid Email Format.\n");
		}
		else if(city.trim().isEmpty() || gender.trim().isEmpty() || blood_Group.trim().isEmpty() || dept.trim().isEmpty()) {
			System.out.println("All Fields Must be Filled.\n");
		}
		else if(mobile_No.trim().length() != 10) {
			System.out.println("Mobile must be in 10 Digits.\n");
		}
		else if(salary<=0) {
			System.out.println("Salary must be greater than zero.\n");
		}
		else {
			return true;
		}
		return false;
	}
}
