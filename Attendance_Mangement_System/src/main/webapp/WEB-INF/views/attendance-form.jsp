
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>
        <c:choose>
            <c:when test="${attendance != null}">
                Edit Attendance
            </c:when>
            <c:otherwise>
                Add Attendance
            </c:otherwise>
        </c:choose>
    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="login-page">

    <div class="login-card">

        <div class="login-header">

            <div class="login-icon">📋</div>

            <h2>
                <c:choose>
                    <c:when test="${attendance != null}">
                        Edit Attendance
                    </c:when>
                    <c:otherwise>
                        Add Attendance
                    </c:otherwise>
                </c:choose>
            </h2>

        </div>

        <div class="welcome-section">

            <h3>Attendance Management</h3>

            <p>Enter the student attendance details below.</p>

        </div>

        <!-- Error Message -->

        <c:if test="${not empty error}">

            <div class="error-message">

                ${error}

            </div>

        </c:if>

        <!-- Success Message -->

        <c:if test="${not empty success}">

            <div class="success-message">

                ${success}

            </div>

        </c:if>

        <!-- Attendance Form -->

        <form action="${pageContext.request.contextPath}/attendance/${attendance != null ? 'update' : 'save'}"
              method="post">

            <!-- ID is required when updating -->

            <c:if test="${attendance != null}">

                <input type="hidden"
                       name="id"
                       value="${attendance.id}">

            </c:if>

            <div class="form-group">

                <label for="studentName">Student Name</label>

                <input type="text"
                       id="studentName"
                       name="studentName"
                       placeholder="Enter student name"
                       value="${attendance.studentName}"
                       required>

            </div>

            <div class="form-group">

                <label for="rollNumber">Roll Number</label>

                <input type="text"
                       id="rollNumber"
                       name="rollNumber"
                       placeholder="Enter roll number"
                       value="${attendance.rollNumber}"
                       required>

            </div>

            <div class="form-group">

                <label for="attendanceDate">Attendance Date</label>

                <input type="date"
                       id="attendanceDate"
                       name="attendanceDate"
                       value="${attendance.attendanceDate}"
                       required>

            </div>

            <div class="form-group">

                <label for="status">Attendance Status</label>

                <select id="status"
                        name="status"
                        required>

                    <option value="">Select Status</option>

                    <option value="PRESENT"
                        ${attendance.status == 'PRESENT' ? 'selected' : ''}>
                        Present
                    </option>

                    <option value="ABSENT"
                        ${attendance.status == 'ABSENT' ? 'selected' : ''}>
                        Absent
                    </option>

                    <option value="LATE"
                        ${attendance.status == 'LATE' ? 'selected' : ''}>
                        Late
                    </option>

                </select>

            </div>

            <div class="form-group">

                <label for="remarks">Remarks</label>

                <textarea id="remarks"
                          name="remarks"
                          placeholder="Enter remarks"
                          rows="3">${attendance.remarks}</textarea>

            </div>

            <button type="submit" class="login-btn">

                <c:choose>

                    <c:when test="${attendance != null}">
                        Update Attendance
                    </c:when>

                    <c:otherwise>
                        Save Attendance
                    </c:otherwise>

                </c:choose>

            </button>

        </form>

        <div class="register-section">

            <a href="${pageContext.request.contextPath}/attendance/list">
                Back to Attendance List
            </a>

        </div>

        <div class="login-footer">

            Student Attendance Management System

        </div>

    </div>

</div>

</body>

</html>
