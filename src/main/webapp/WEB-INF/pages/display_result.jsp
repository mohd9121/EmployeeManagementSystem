<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>
    <%@taglib  uri="http://java.sun.com/jsp/jstl/core"  prefix="c"%>
    <%@taglib  uri="http://www.springframework.org/tags/form"  prefix="frm"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<center>

<frm:form action="search"  modelAttribute="emp">
 <table align="center" bgcolor="cyan">
<tr>
<td>Employee Name</td>
<td><frm:input path="ename"/></td>
</tr>

     <tr>
<td>Employee Salary</td>
<td><frm:input path="sal"/></td>
 </tr>
 
    <tr>
<td>Employee Job</td>
<td><frm:input path="job"/></td>
</tr>

    <tr>
<td>Employee deptno</td>
<td><frm:select path="deptno">
  <frm:option value="10">10</frm:option>
  <frm:option value="20">20</frm:option>
  <frm:option value="30">30</frm:option>
</frm:select>
</td>
  </tr>
  <tr>
  <td><input type="submit" value="search"></td>
  <td> <input type="reset" value="Cancel"></td>
</tr>
</table>
</frm:form>


<c:choose>
   <c:when test="${!empty empList}" >
   <h2>Employee Report</h2>
   <table border= "1" align="center" bgcolor="cyan">
   <tr style="color:red">
     <th>Empno</th> <th>Ename</th> <th>Job</th> <th>Salary</th> <th>Deptno</th>
   </tr>
   <c:forEach var="emp" items="${empList}">
    <tr style="color:black" >
       <td>${emp.empno}</td> 
       <td>${emp.ename}</td> 
       <td>${emp.job}</td> 
       <td>${emp.sal}</td>
       <td>${emp.deptno}</td>
       <td> <a href="edit?no=${emp.empno}">Edit</a> &nbsp;&nbsp;
             <a onclick="return confirm('Are you want to delete Employee details')" href="delete?no=${emp.empno}">Delete</a>
       </td>
   </tr>
   
   </c:forEach>
         </table>
   
   </c:when>
<c:otherwise>
      <h2>Data Not Found</h2>
</c:otherwise>

</c:choose>
<h2 style="color:green" >${ResultMsg}</h2>
<h2><a href="register">Add a Employee</a></h2>
<h2><a href="./">Home</a></h2>
</center>
</body>
</html>