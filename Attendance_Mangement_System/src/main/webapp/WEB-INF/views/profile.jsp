
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="dashboard-container">

    <!-- Sidebar -->
    <aside class="sidebar">

        <div class="sidebar-logo">
            <h2>Attendance System</h2>
        </div>

        <nav class="sidebar-nav">

            <a href="${pageContext.request.contextPath}/students/profile"
               class="nav-link">
                My Profile
            </a>

        </nav>

        <div class="sidebar-footer">

            <div class="profile-info">
                <div class="profile-icon">
                    <c:out value="${student.fullname.substring(0,1)}"/>
                </div>

                <span>
                    <c:out value="${student.fullname}"/>
                </span>
            </div>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post">

                <button type="submit" class="logout-button">
                    Logout
                </button>

            </form>

        </div>

    </aside>

    <!-- Main Content -->
    <main class="main-content">

        <!-- Header -->
        <header class="dashboard-header">

            <div>
                <h1>My Profile</h1>
                <p>View your personal account information.</p>
            </div>

            <div class="header-user">
                Welcome,
                <strong>
                    <c:out value="${student.fullname}"/>
                </strong>
            </div>

        </header>

        <!-- Welcome Section -->
        <section class="welcome-banner">

            <div class="banner-symbol">
                <c:out value="${student.fullname.substring(0,1)}"/>
            </div>

            <div>
                <h2>
                    <c:out value="${student.fullname}"/>
                </h2>

                <p>Student Profile</p>
            </div>

        </section>

        <!-- Profile Details -->
        <section class="quick-actions-section">

            <h2 class="section-title">Personal Information</h2>

            <div class="quick-actions-grid">

                <div class="action-card">
                    <div class="action-icon">🆔</div>
                    <div class="action-details">
                        <h3>Student ID</h3>
                        <p><c:out value="${student.id}"/></p>
                    </div>
                </div>

                <div class="action-card">
                    <div class="action-icon">📧</div>
                    <div class="action-details">
                        <h3>Email Address</h3>
                        <p><c:out value="${student.email}"/></p>
                    </div>
                </div>

                <div class="action-card">
                    <div class="action-icon">📱</div>
                    <div class="action-details">
                        <h3>Contact Number</h3>
                        <p><c:out value="${student.contact}"/></p>
                    </div>
                </div>

                <div class="action-card">
                    <div class="action-icon">👤</div>
                    <div class="action-details">
                        <h3>Account Role</h3>
                        <p><c:out value="${student.role}"/></p>
                    </div>
                </div>

            </div>

        </section>

        <footer class="dashboard-footer">
            Student Attendance Management System
        </footer>

    </main>

</div>

</body>
</html>
