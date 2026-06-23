package in.kce.service;

import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {
    EmployeeDAO empdao;
    public boolean saveEmployee(int empId, String empName, String designation) {
        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(designation);
        boolean result = new EmployeeDAO().saveEmployee(emp);
        return result;
    }
    public boolean updateEmployee(int empId, String empName, String designation) {
        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(designation);
        boolean result=new EmployeeDAO().updateEmployee(emp);
        return result;
    }
    public boolean deleteEmployee(int empId) {
        boolean result=new EmployeeDAO().deleteEmployee(empId);
        return result;
    }
    public Employee getEmployee(int empId) {
        Employee employee=new EmployeeDAO().getEmployee(empId);
        return employee;
    }
    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> employeeList=new EmployeeDAO().getAllEmployees();
        return employeeList;
    }
}