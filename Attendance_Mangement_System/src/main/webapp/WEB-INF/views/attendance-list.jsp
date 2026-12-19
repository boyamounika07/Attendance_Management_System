
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Attendance Records</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="dashboard-container">

    <!-- SIDEBAR -->
    <aside class="sidebar">

        <div class="sidebar-logo">
            <h2>AttendEase</h2>
            <p>Attendance Portal</p>
        </div>

        <nav class="sidebar-nav">

            <h4>MAIN MENU</h4>

            <a href="${pageContext.request.contextPath}/attendance/dashboard"
               class="nav-link">
                <span>🏠</span>
                Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/attendance/list"
               class="nav-link active">
                <span>📋</span>
                Attendance Records
            </a>

            <a href="${pageContext.request.contextPath}/attendance/new"
               class="nav-link">
                <span>➕</span>
                Mark Attendance
            </a>

        </nav>

        <div class="sidebar-footer">

            <div class="profile-info">
                <div class="profile-icon">👤</div>

                <div>
                    <h4>
                        <c:out value="${sessionScope.fullname}" />
                    </h4>
                    <p>Portal Admin</p>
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


    <!-- MAIN CONTENT -->
    <main class="main-content">

        <!-- PAGE HEADER -->
        <header class="dashboard-header">

            <div>
                <h1>Attendance Records</h1>
                <p>View and manage all student attendance records.</p>
            </div>

            <div class="header-user">
                Welcome,
                <strong>
                    <c:out value="${sessionScope.fullname}" />
                </strong>
            </div>

        </header>


        <!-- WELCOME BANNER -->
        <section class="welcome-banner">

            <div>
                <h2>Attendance Management</h2>
                <p>
                    Keep track of student attendance and manage
                    daily records efficiently.
                </p>
            </div>

            <div class="banner-symbol">📋</div>

        </section>


        <!-- RECORDS SECTION -->
        <section class="quick-actions-section">

            <div class="section-title">
                <h2>All Attendance Records</h2>
                <p>Search, view and manage attendance information.</p>
            </div>

            <!-- ADD ATTENDANCE BUTTON -->
            <div>
                <a href="${pageContext.request.contextPath}/attendance/new"
                   class="login-btn"
                   style="display:inline-flex; width:auto; height:auto;
                          padding:13px 20px; align-items:center;
                          justify-content:center; text-decoration:none;
                          margin-bottom:22px;">
                    + Mark Attendance
                </a>
            </div>


            <!-- SEARCH INPUT -->
            <input
                type="text"
                id="searchInput"
                placeholder="Search by name, roll number or status..."
                aria-label="Search attendance records"
                style="width:100%; max-width:400px; height:45px;
                       padding:0 14px; margin-bottom:22px;
                       border:1px solid #cbd5e1; border-radius:7px;
                       font-size:14px;">


            <!-- ATTENDANCE TABLE -->
            <div style="width:100%; overflow-x:auto; background:#ffffff;
                        border-radius:12px; padding:15px;">

                <table id="attendanceTable"
                       style="width:100%; min-width:850px;
                              border-collapse:collapse; text-align:left;">

                    <thead>
                        <tr>
                            <th style="padding:15px; background:#edf3fa;">ID</th>
                            <th style="padding:15px; background:#edf3fa;">Student Name</th>
                            <th style="padding:15px; background:#edf3fa;">Roll Number</th>
                            <th style="padding:15px; background:#edf3fa;">Date</th>
                            <th style="padding:15px; background:#edf3fa;">Status</th>
                            <th style="padding:15px; background:#edf3fa;">Remarks</th>
                            <th style="padding:15px; background:#edf3fa;">Actions</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="a" items="${records}">

                            <tr>

                                <td style="padding:14px;">
                                    <c:out value="${a.id}" />
                                </td>

                                <td style="padding:14px;">
                                    <c:out value="${a.studentName}" />
                                </td>

                                <td style="padding:14px;">
                                    <c:out value="${a.rollNumber}" />
                                </td>

                                <td style="padding:14px;">
                                    <c:out value="${a.attendanceDate}" />
                                </td>

                                <td style="padding:14px;">
                                    <c:choose>
                                        <c:when test="${a.status == 'Present'}">
                                            <span style="color:#218653; background:#e5f6ed;
                                                         padding:6px 12px; border-radius:20px;">
                                                Present
                                            </span>
                                        </c:when>

                                        <c:when test="${a.status == 'Absent'}">
                                            <span style="color:#c43d3d; background:#fdeaea;
                                                         padding:6px 12px; border-radius:20px;">
                                                Absent
                                            </span>
                                        </c:when>

                                        <c:otherwise>
                                            <c:out value="${a.status}" />
                                        </c:otherwise>
                                    </c:choose>
                                </td>

                                <td style="padding:14px;">
                                    <c:out value="${a.remarks}" />
                                </td>

                                <td style="padding:14px; white-space:nowrap;">

                                    <a href="${pageContext.request.contextPath}/attendance/edit?id=${a.id}"
                                       style="color:#1565c0; text-decoration:none;">
                                        Edit
                                    </a>

                                    <form action="${pageContext.request.contextPath}/attendance/delete"
                                          method="post"
                                          style="display:inline;"
                                          onsubmit="return confirm('Delete this attendance record?');">

                                        <input type="hidden"
                                               name="id"
                                               value="${a.id}">

                                        <button type="submit"
                                                style="border:none; background:#fff0f0;
                                                       color:#c43d3d; padding:7px 10px;
                                                       border-radius:5px; cursor:pointer;
                                                       margin-left:8px;">
                                            Delete
                                        </button>

                                    </form>

                                </td>

                            </tr>

                        </c:forEach>


                        <!-- NO RECORDS -->
                        <c:if test="${empty records}">
                            <tr>
                                <td colspan="7"
                                    style="text-align:center; padding:30px;">
                                    No attendance records found.
                                </td>
                            </tr>
                        </c:if>

                    </tbody>

                </table>

            </div>

        </section>


        <!-- FOOTER -->
        <footer class="dashboard-footer">
            <p>Student Attendance Management System</p>
            <p>© 2026 All Rights Reserved</p>
        </footer>

    </main>

</div>


<!-- SEARCH FUNCTIONALITY -->
<script>
    document.getElementById("searchInput")
        .addEventListener("input", function () {

            let searchValue = this.value.toLowerCase();

            document.querySelectorAll("#attendanceTable tbody tr")
                .forEach(function(row) {

                    row.style.display =
                        row.innerText.toLowerCase().includes(searchValue)
                            ? ""
                            : "none";

                });
        });
</script>

</body>
</html>
