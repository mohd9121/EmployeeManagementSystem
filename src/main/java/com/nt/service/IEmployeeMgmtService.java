package com.nt.service;

import java.util.List;

import com.nt.entity.Employee;

public interface IEmployeeMgmtService 
{
  public List<Employee> showAllEmployees();
  
  public String showRegister(Employee emp);
  
  public Employee editEmployeeById(int id);
  
  public String showEditedEmployees(Employee emp);
  
  public String deleteEmployeesById(int id);
  
  public List<Employee> showEmpByDynamicSearch(Employee emp);
}
