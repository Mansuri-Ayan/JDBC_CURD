<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error</title>
</head>
<body>
	<section>
		<h1>Error</h1>
		<h2><%= (exception != null && exception.getMessage() != null) ? exception.getMessage() : "An error occurred." %></h2>
		<a href="list">Back to User List</a>
	</section>
</body>
</html>
