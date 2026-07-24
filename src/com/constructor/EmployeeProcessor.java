package com.constructor;
import java.util.Scanner;
public class EmployeeProcessor {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Employeeid:");
		
		int  Employeeid=sc.nextInt();
		sc.nextLine();
		System.out.print("Enter Employeename:");
		String Employeename=sc.nextLine();
		
		System.out.print("Enter Currentdesignation:");
		String Currentdesignation=sc.nextLine();
		
		System.out.print("Enter Employeesalary:");
		double Employeesalary=sc.nextDouble();
		
		System.out.print("Enter Employee Rating:");
		int Rating=sc.nextInt();
		Employee e=new Employee(Employeeid,Employeename,Currentdesignation,Employeesalary,Rating);
		System.out.println("Employee Details");
		System.out.println("*****Before Promotion*****");
		System.out.println("Employee Id:"+e.getempid());
		System.out.println("Name:"+e.getname());
		System.out.println("Designation:"+e.getdesignation());
		System.out.println("Salary:"+e.getsalary());
	    System.out.println("Perfromance Rating:"+e.getperformanceRating());
	  
	    System.out.println("*****After Promotion*****");
	    e.setdesignation("senior developer");
  	  System.out.println("New Designation:"+e.getdesignation());
  	  System.out.println("Developer updated");
        System.out.println("Salary$:"+e.getsalary());
	    
		e.promoteEmployee();
		sc.close();
		
	}

}
