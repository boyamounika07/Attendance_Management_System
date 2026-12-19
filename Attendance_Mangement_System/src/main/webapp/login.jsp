
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Portal | Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <!-- LOGIN PAGE CONTAINER -->
    <div class="login-page">

        <!-- LOGIN CARD -->
        <div class="login-card">

            <!-- HEADER -->
            <header class="login-header">

                <div class="login-icon">&#127891;</div>

                <h2>STUDENT PORTAL</h2>

                <p>ATTENDANCE MANAGEMENT SYSTEM</p>

            </header>


            <!-- WELCOME MESSAGE -->
            <section class="welcome-section">

                <h1>Welcome Back!</h1>

                <p>Please login to your account</p>

            </section>


            <!-- SUCCESS MESSAGE -->
            <c:if test="${param.registered == 'success'}">

                <div class="success-message">
                    Registration successful! Please login.
                </div>

            </c:if>


            <!-- ERROR MESSAGE -->
            <c:if test="${not empty error}">

                <div class="error-message">
                    <c:out value="${error}" />
                </div>

            </c:if>


            <!-- LOGIN FORM -->
            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <!-- EMAIL FIELD -->
                <div class="form-group">

                    <label for="email">Email Address</label>

                    <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Enter your email address"
                        autocomplete="email"
                        required>

                </div>


                <!-- PASSWORD FIELD -->
                <div class="form-group">

                    <label for="password">Password</label>

                    <input
                        type="password"
                        id="password"
                        name="password"
                        placeholder="Enter your password"
                        autocomplete="current-password"
                        required>

                </div>


                <!-- LOGIN BUTTON -->
                <button type="submit" class="login-btn">
                    Login
                </button>

            </form>


            <!-- REGISTER LINK -->
            <div class="register-section">

                <p>
                    Don't have an account?

                    <a href="${pageContext.request.contextPath}/register">
                        Register Now
                    </a>
                </p>

            </div>


            <!-- FOOTER -->
            <footer class="login-footer">

                <p>
                    © 2026 Student Attendance Management System
                </p>

            </footer>

        </div>

    </div>

</body>
</html>
