
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Attendance Management Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="dashboard-container">

    <!-- LEFT SIDEBAR -->
    <aside class="sidebar">

        <div class="sidebar-logo">
            <h2>AttendEase</h2>
            <p>Attendance Portal</p>
        </div>

        <nav class="sidebar-nav">

            <h4>MAIN MENU</h4>

            <a href="${pageContext.request.contextPath}/attendance/dashboard"
               class="nav-link active">
                <span>🏠</span> Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/attendance/list"
               class="nav-link">
                <span>📋</span> Attendance Records
            </a>

            <a href="${pageContext.request.contextPath}/attendance/new"
               class="nav-link">
                <span>➕</span> Mark Attendance
            </a>

        </nav>

        <div class="sidebar-footer">

            <div class="profile-info">
                <div class="profile-icon">👤</div>
                <div>
                    <h4>
                        <c:out value="${sessionScope.fullname}" />
                    </h4>
                    <p>Administrator</p>
                </div>
            </div>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post">
                <button type="submit" class="logout-button">
                    Logout
                </button>
            </form>

        </div>

    </aside>


    <!-- MAIN DASHBOARD -->
    <main class="main-content">

        <!-- HEADER -->
        <header class="dashboard-header">

            <div>
                <h1>Dashboard</h1>
                <p>Welcome to your Attendance Management System.</p>
            </div>

            <div class="header-user">
                <span>Welcome,</span>
                <strong>
                    <c:out value="${sessionScope.fullname}" />
                </strong>
            </div>

        </header>


        <!-- WELCOME BANNER -->
        <section class="welcome-banner">

            <div>
                <h2>Welcome Back!</h2>
                <p>
                    Manage student attendance and monitor daily records
                    from one place.
                </p>
            </div>

            <div class="banner-symbol">📊</div>

        </section>


        <!-- STATISTICS SECTION -->
        <section class="statistics-section">

            <div class="section-title">
                <h2>Attendance Overview</h2>
                <p>Today's attendance summary</p>
            </div>

            <div class="statistics-grid">

                <!-- TOTAL RECORDS -->
                <div class="stat-card total">
                    <div class="stat-heading">
                        <h3>Total Records</h3>
                        <span>📁</span>
                    </div>

                    <h1>
                        <c:out value="${totalRecords}" />
                    </h1>

                    <p>Overall attendance records</p>
                </div>


                <!-- PRESENT TODAY -->
                <div class="stat-card present">
                    <div class="stat-heading">
                        <h3>Present Today</h3>
                        <span>✅</span>
                    </div>

                    <h1>
                        <c:out value="${presentToday}" />
                    </h1>

                    <p>Students marked present</p>
                </div>


                <!-- ABSENT TODAY -->
                <div class="stat-card absent">
                    <div class="stat-heading">
                        <h3>Absent Today</h3>
                        <span>❌</span>
                    </div>

                    <h1>
                        <c:out value="${absentToday}" />
                    </h1>

                    <p>Students marked absent</p>
                </div>

            </div>

        </section>


        <!-- QUICK ACTIONS -->
        <section class="quick-actions-section">

            <div class="section-title">
                <h2>Quick Actions</h2>
                <p>Choose an operation to continue</p>
            </div>

            <div class="quick-actions-grid">

                <!-- MARK ATTENDANCE -->
                <a href="${pageContext.request.contextPath}/attendance/new"
                   class="action-card">

                    <div class="action-icon">➕</div>

                    <div class="action-details">
                        <h3>Mark Attendance</h3>
                        <p>Create a new attendance entry.</p>
                    </div>

                    <span class="arrow">→</span>

                </a>


                <!-- VIEW RECORDS -->
                <a href="${pageContext.request.contextPath}/attendance/list"
                   class="action-card">

                    <div class="action-icon">📄</div>

                    <div class="action-details">
                        <h3>View Attendance</h3>
                        <p>View and manage attendance records.</p>
                    </div>

                    <span class="arrow">→</span>

                </a>

            </div>

        </section>


        <!-- FOOTER -->
        <footer class="dashboard-footer">
            <p>Student Attendance Management System</p>
            <p>© 2026 All Rights Reserved</p>
        </footer>

    </main>

</div>

</body>
</html>
