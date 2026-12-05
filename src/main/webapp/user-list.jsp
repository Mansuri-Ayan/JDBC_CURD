<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="user.model.User"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
</head>
<body>
	<h1>User List</h1>
	<%
	@SuppressWarnings("unchecked")
	List<User> listEmployees = (List<User>) request.getAttribute("listUser");
	int userCount = (listEmployees != null) ? listEmployees.size() : 0;
	%>
	<p>Total Users: <%=userCount%></p>
	<form action="new" method="get">
		<button type="submit">Add New User</button>
	</form>
	<%
	if (listEmployees != null && !listEmployees.isEmpty()) {
	%>
	<table>
		<thead>
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Email</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (User emp : listEmployees) {
				String safeName = emp.getName() != null
						? emp.getName().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
						: "";
				String safeEmail = emp.getEmail() != null
						? emp.getEmail().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
						: "";
			%>
			<tr>
				<td><%=emp.getId()%></td>
				<td><%=safeName%></td>
				<td><%=safeEmail%></td>
				<td>
					<a href="edit?id=<%=emp.getId()%>">Edit</a>
					<a href="delete?id=<%=emp.getId()%>">Delete</a>
				</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	<%
	} else {
	%>
	<p>No users found.</p>
	<%
	}
	%>
</body>
</html>
