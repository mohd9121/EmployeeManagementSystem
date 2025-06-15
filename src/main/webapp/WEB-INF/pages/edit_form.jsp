<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>
    <%@taglib uri="http://www.springframework.org/tags/form" prefix="frm" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<frm:form method="POST" action="edit"  modelAttribute="emp">
<table align="center" bgcolor="cyan">

<tr>
<td>Employee No</td>
<td><frm:input path="empno" readonly="true"/></td>
</tr>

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
  <td><input type="submit" value="Edit Employee"></td>
  <td> <input type="reset" value="Cancel"></td>
</tr>
</table>
</frm:form>
</body>
</html>