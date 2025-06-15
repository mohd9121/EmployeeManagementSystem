package com.nt.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee;
import com.nt.repository.IEmployeeRepository;

@Service
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService 
{

	@Autowired
   private IEmployeeRepository emprepo;
	
	
	public List<Employee> showAllEmployees() 
	{
		List<Employee> list=StreamSupport.stream(emprepo.findAll().spliterator(), false).toList();
		return list.stream().sorted((e1,e2)->e1.getEname().compareTo(e2.getEname())).toList();
	}


	@Override
	public String showRegister(Employee emp)
	{
	  int id=emprepo.save(emp).getEmpno();
		return "Employee Registered with Empno: "+id;
	}


	@Override
	public Employee editEmployeeById(int id) 
	{
		Employee emp=emprepo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id"));
		return emp;
	}
	
	@Override
	public String showEditedEmployees(Employee emp) 
	{
		int id=emprepo.save(emp).getEmpno();
		return "Employee Empno: "+id+" with has been Updated";
	}
	
	@Override
	public String deleteEmployeesById(int id)
	{
		
		 emprepo.deleteById(id);
		 return "Employee Empno:"+id+" was deleted";
	}

	@Override
	public List<Employee> showEmpByDynamicSearch(Employee emp) 
	{
		if(emp.getEname().equalsIgnoreCase(" ")||emp.getEname().length()==0)
			emp.setEname(null);
		
		if(emp.getJob().equalsIgnoreCase(" ")||emp.getJob().length()==0)
			emp.setJob(null);
		
		Example example=Example.of(emp);
		List<Employee> list=emprepo.findAll(example);
		return list;
	}
}
