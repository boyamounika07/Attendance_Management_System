
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Portal - Register</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="login-page">

    <div class="login-card">

        <div class="login-header">
            <div class="login-icon">
                🎓
            </div>
            <h2>Student Registration</h2>
            <p>Create your student account</p>
        </div>

        <div class="welcome-section">
            <h3>Welcome!</h3>
            <p>Please fill in the details to register.</p>
        </div>

        <c:if test="${not empty error}">
            <div class="error-message">
                ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <div class="form-group">
                <label for="fullname">Full Name</label>
                <input type="text"
                       id="fullname"
                       name="fullname"
                       placeholder="Enter your full name"
                       value="${param.fullname}"
                       required>
            </div>

            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email"
                       id="email"
                       name="email"
                       placeholder="Enter your email"
                       value="${param.email}"
                       required>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password"
                       id="password"
                       name="password"
                       placeholder="Enter your password"
                       required>
            </div>

            <div class="form-group">
                <label for="contact">Contact Number</label>
                <input type="text"
                       id="contact"
                       name="contact"
                       placeholder="Enter your contact number"
                       value="${param.contact}"
                       required>
            </div>

            <button type="submit" class="login-btn">
                Register
            </button>

        </form>

        <div class="register-section">
            <p>
                Already have an account?
                <a href="${pageContext.request.contextPath}/login">
                    Login Now
                </a>
            </p>
        </div>

        <div class="login-footer">
            <p>Student Attendance Management System</p>
        </div>

    </div>

</div>

</body>
</html>
