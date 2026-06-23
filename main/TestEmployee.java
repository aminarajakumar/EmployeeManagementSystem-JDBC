package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
	public static void main(String[] args) {

		System.out.println("Employee Management\n"
				+ "1. Store Employee\n"
				+ "2. Update Employee\n"
				+ "3. Fetch one Employee\n"
				+ "4. Fetch All Employee\n"
				+ "5. Delete Employee");

		Scanner sc = new Scanner(System.in);
		int option = sc.nextInt();
		switch (option) {

		case 1: {
			System.out.println("Enter Id:");
			int empId = sc.nextInt();
			System.out.println("Enter Name:");
			String empName = sc.next();
			System.out.println("Enter Designation:");
			String designation = sc.next();
			EmployeeService employeeService = new EmployeeService();
			boolean result = employeeService.saveEmployee(empId, empName, designation);
			if (result)
				System.out.println("Employee Stored");
			else
				System.out.println("Employee Not Stored");
			break;
		}

		case 2: {
			System.out.println("Enter Id:");
			int empId = sc.nextInt();
			System.out.println("Enter Name:");
			String empName = sc.next();
			System.out.println("Enter Designation:");
			String designation = sc.next();
			EmployeeService employeeService = new EmployeeService();
			boolean result = employeeService.updateEmployee(empId, empName, designation);
			if (result)
				System.out.println("Employee Updated");
			else
				System.out.println("Employee Not Updated");
			break;
		}
		case 3: {
			System.out.println("Enter Id:");
			int empId = sc.nextInt();
			Employee employee = new EmployeeService().getEmployee(empId);
			System.out.println("Employee ID: "+employee.getEmpId());
			System.out.println("Employee Name: "+employee.getEmpName());
			System.out.println("Designation: "+employee.getDesignation());
			break;
		}
		case 4: {
			ArrayList<Employee> list =new EmployeeService().getAllEmployees();
			for(Employee employee : list) {
				System.out.println("Employee ID: "+employee.getEmpId());
				System.out.println("Employee Name: "+employee.getEmpName());
				System.out.println("Designation: "+employee.getDesignation());
				System.out.println();
			}

			break;
		}
		case 5: {
			System.out.println("Enter Id:");
			int empId = sc.nextInt();
			boolean result = new EmployeeService().deleteEmployee(empId);
			if (result)
				System.out.println("Employee Deleted");
			else
				System.out.println("Employee Not Deleted");
			break;
		}

		default:
			System.out.println("Invalid Choice");
		}

		sc.close();
	}
}