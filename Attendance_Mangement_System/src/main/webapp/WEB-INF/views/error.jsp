<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

<title>Error</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

	<div class="auth-container">

		<div class="auth-card">

			<h1>Something went wrong!</h1>

			<div class="error">
				<c:out value="${error}" />
			</div>

			<a href="${pageContext.request.contextPath}/attendance/list"
				class="btn-primary"> Back to Dashboard </a>

		</div>

	</div>

</body>
</html>