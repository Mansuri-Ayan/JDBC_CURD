<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="user.model.User"%>
<%
User user = (User) request.getAttribute("user");
boolean isEdit = (user != null);
String nameValue = (isEdit && user.getName() != null)
		? user.getName().replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;")
		: "";
String emailValue = (isEdit && user.getEmail() != null)
		? user.getEmail().replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;")
		: "";
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><%= isEdit ? "Edit User" : "Add New User" %></title>
</head>
<body>
	<h1><%= isEdit ? "Edit User" : "Add New User" %></h1>
	<form action="<%= isEdit ? "update" : "insert" %>" method="post">
		<% if (isEdit) { %>
		<input type="hidden" name="id" value="<%= user.getId() %>">
		<% } %>
		<div>
			<label for="name">Name:</label>
			<input type="text" id="name" name="name" value="<%= nameValue %>" required>
		</div>
		<div>
			<label for="email">Email:</label>
			<input type="email" id="email" name="email" value="<%= emailValue %>" required>
		</div>
		<div>
			<button type="submit"><%= isEdit ? "Update" : "Save" %></button>
			<a href="list">Cancel</a>
		</div>
	</form>
</body>
</html>
