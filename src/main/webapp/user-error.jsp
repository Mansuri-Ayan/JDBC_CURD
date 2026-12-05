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
		<h2><%= exception.getMessage() %></h2>
	</section>
</body>
</html>