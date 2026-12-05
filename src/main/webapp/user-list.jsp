<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="user.model.User"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="new" ><button>new</button></form>
	<table>
		<%
		@SuppressWarnings("unchecked")
		List<User> listEmployees = (List<User>) request.getAttribute("listUser");
		if (listEmployees != null && !listEmployees.isEmpty()) {
			for (User emp : listEmployees) {
		%>
		<tr>
			<td><%=emp.getId()%></td>
			<td><%=emp.getName()%></td>
			<td><%=emp.getEmail()%></td>
			<td>
			<a href="delete?id=<%= emp.getId() %>">Delete</a>
			</td>
		</tr>
		<%
		}
		}
		else{
		
		%>
		<h1>noting</h1>
		
		
		<%  }%>
		
		
	</table>
</body>
</html>