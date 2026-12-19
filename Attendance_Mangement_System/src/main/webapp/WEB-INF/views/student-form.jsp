<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

<title>Student Form</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

	<div class="auth-container">

		<div class="auth-card">

			<c:choose>

				<c:when test="${not empty student}">
					<h1>Edit Student</h1>
				</c:when>

				<c:otherwise>
					<h1>Add Student</h1>
				</c:otherwise>

			</c:choose>

			<c:if test="${not empty error}">
				<div class="error">
					<c:out value="${error}" />
				</div>
			</c:if>

			<c:choose>

				<c:when test="${not empty student}">

					<form action="${pageContext.request.contextPath}/students/update"
						method="post">

						<input type="hidden" name="id" value="${student.id}">
				</c:when>

				<c:otherwise>

					<form action="${pageContext.request.contextPath}/students/create"
						method="post">
				</c:otherwise>

			</c:choose>

			<label>Full Name</label> <input type="text" name="fullname"
				value="<c:out value='${student.fullname}'/>" minlength="3" required>

			<label>Email</label> <input type="email" name="email"
				value="<c:out value='${student.email}'/>" required>

			<c:if test="${empty student}">

				<label>Temporary Password</label>

				<input type="password" name="password" minlength="8" required>

			</c:if>

			<label>Contact</label> <input type="tel" name="contact"
				value="<c:out value='${student.contact}'/>" pattern="[0-9]{10,15}"
				required>

			<button type="submit" class="btn-primary">Save Student</button>

			</form>

			<a href="${pageContext.request.contextPath}/students/list"
				class="back-link"> Back to Students </a>

		</div>

	</div>

</body>
</html>