package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.entity.Employee;
import com.nt.service.IEmployeeMgmtService;

@Controller
public class EmployeeControllerOperational 
{
	@Autowired
	private IEmployeeMgmtService empservice;
	
	@GetMapping("/")
   public String showHome()
   {
	   return "welcome";
   }
	
	@GetMapping("/display")
	public String showEmployees(Map<String,Object>map,@ModelAttribute("emp") Employee emp)
	{
		List<Employee> list=empservice.showAllEmployees();
		map.put("empList", list);
		return "display_result";
	}
	
	@GetMapping("/register")
	public String showRegister(@ModelAttribute("emp") Employee emp)
	{
		return "display_form";
	}
	
	@PostMapping("/register")
	public String displayRegistered(RedirectAttributes arr,@ModelAttribute("emp") Employee emp)
	{
		String msg=empservice.showRegister(emp);
		arr.addAttribute("ResultMsg", msg);
		return "redirect:display";
	}
	
	@GetMapping("/edit")
	public String showEdit(@RequestParam("no") int no,@ModelAttribute("emp") Employee emp)
	{
		Employee emp2=empservice.editEmployeeById(no);
		BeanUtils.copyProperties(emp2, emp);   
		return "edit_form";
	}
	
	@PostMapping("/edit")
	public String getEditedEmpDetails(@ModelAttribute("emp") Employee emp,RedirectAttributes attrs)
	{
		String msg=empservice.showEditedEmployees(emp);
		attrs.addFlashAttribute("resultMsg", msg);
		return "redirect:display";
	}
	
	@GetMapping("/delete")
	public String deleteEmployee(RedirectAttributes attrs,@RequestParam("no") int no)
	{
		String msg=empservice.deleteEmployeesById(no);
		attrs.addFlashAttribute("resultMsg", msg);
		return "forward:display";
	}
	
	@PostMapping("/search")
	public String showEmployeeBySearch(@ModelAttribute("emp") Employee emp,Map<String,Object>map)
	{
		List<Employee> list=empservice.showEmpByDynamicSearch(emp);
		map.put("empList", list);
	   	return "display_result";
	}
}
