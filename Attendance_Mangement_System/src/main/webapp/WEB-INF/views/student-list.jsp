<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>

<head>

<title>Manage Students</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

	<div class="layout">

		<aside class="sidebar">

			<h2>Student Portal</h2>

			<a href="${pageContext.request.contextPath}/students/dashboard">
				Dashboard </a> <a
				href="${pageContext.request.contextPath}/students/list">
				Students </a> <a href="${pageContext.request.contextPath}/students/new">
				Add Student </a> <a href="${pageContext.request.contextPath}/logout">
				Logout </a>

		</aside>

		<main class="main-content">

			<header class="topbar">

				<h2>Student Management</h2>

				<span> Welcome, <c:out value="${sessionScope.fullname}" />
				</span>

			</header>

			<div class="stats-grid">

				<div class="stat-card">
					<h3>Total Students</h3>
					<h1>
						<c:out value="${totalStudents}" />
					</h1>
				</div>

			</div>

			<div class="content-card">

				<div class="table-header">

					<h2>All Students</h2>

					<a href="${pageContext.request.contextPath}/students/new"
						class="btn-primary"> + Add Student </a>

				</div>

				<input type="text" id="searchInput" placeholder="Search students..."
					class="search-input">

				<div class="table-wrapper">

					<table id="studentTable">

						<thead>

							<tr>
								<th>ID</th>
								<th>Full Name</th>
								<th>Email</th>
								<th>Contact</th>
								<th>Actions</th>
							</tr>

						</thead>

						<tbody>

							<c:forEach var="s" items="${students}">

								<tr>

									<td><c:out value="${s.id}" /></td>

									<td><c:out value="${s.fullname}" /></td>

									<td><c:out value="${s.email}" /></td>

									<td><c:out value="${s.contact}" /></td>

									<td class="actions"><a class="edit-link"
										href="${pageContext.request.contextPath}/students/edit?id=${s.id}">
											Edit </a>

										<form
											action="${pageContext.request.contextPath}/students/delete"
											method="post" class="inline-form"
											onsubmit="return confirm('Are you sure you want to delete this student?');">

											<input type="hidden" name="id" value="${s.id}">

											<button type="submit" class="delete-btn">Delete</button>

										</form></td>

								</tr>

							</c:forEach>

							<c:if test="${empty students}">

								<tr>
									<td colspan="5">No students found.</td>
								</tr>

							</c:if>

						</tbody>

					</table>

				</div>

			</div>

		</main>

	</div>

	<script>
		document.getElementById("searchInput").addEventListener(
				"keyup",
				function() {

					let value = this.value.toLowerCase();

					let rows = document
							.querySelectorAll("#studentTable tbody tr");

					rows.forEach(function(row) {

						row.style.display = row.innerText.toLowerCase()
								.includes(value) ? "" : "none";

					});

				});
	</script>

</body>
</html>