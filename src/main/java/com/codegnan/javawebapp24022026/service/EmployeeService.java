package com.codegnan.javawebapp24022026.service;

import java.util.ArrayList;

import com.codegnan.javawebapp24022026.dao.EmployeeDao;
import com.codegnan.javawebapp24022026.entity.Employee;

public class EmployeeService {

	EmployeeDao EmployeeDao = new EmployeeDao();
	public boolean signUp(Employee employee) {
		return EmployeeDao.insertEmployee(employee);
	}
	
	public boolean signIn(Employee employee) {
		return EmployeeDao.searchEmployeeByEmailAndPassword(employee);
	}
	
	public ArrayList<Employee> displayEmployees() {
		return EmployeeDao.selectAllEmployees();
	}
	
	public boolean updateEmployeeLoginPassword(int employeeId, String password) {
		 return EmployeeDao.updateEmployeeLoginPassword(employeeId, password);	
	}
	
	public boolean updateEmployeeEmailId(int employeeId, String newEmailId) {
		return EmployeeDao.updateEmployeeEmailId(employeeId, newEmailId);
	}
	
	public boolean deleteEmployeeByEmployeeId(int employeeId) {
		   return EmployeeDao.removeEmployeeByEmployeeId(employeeId);
	}
}

