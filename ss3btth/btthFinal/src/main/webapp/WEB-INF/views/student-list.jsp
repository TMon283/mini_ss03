<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>StudentHub - Danh sach sinh vien</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        table { border-collapse: collapse; width: 100%; margin-top: 16px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background: #f3f3f3; }
        .status-dang-hoc { color: #2e7d32; font-weight: bold; }
        .status-bao-luu { color: #ef6c00; font-weight: bold; }
        .status-tot-nghiep { color: #1565c0; font-weight: bold; }
        .toolbar a { margin-right: 10px; }
        .message { margin-top: 10px; color: #444; }
    </style>
</head>
<body>
<h2>StudentHub - Quan ly sinh vien</h2>

<div class="toolbar">
    <a href="${pageContext.request.contextPath}/students">Tat ca</a>
    <a href="${pageContext.request.contextPath}/students?sortBy=name">Sap xep ten A-Z</a>
    <a href="${pageContext.request.contextPath}/students?sortBy=gpa">Sap xep GPA cao -> thap</a>
    <a href="${pageContext.request.contextPath}/students?faculty=CNTT">Loc khoa CNTT</a>
    <a href="${pageContext.request.contextPath}/dashboard">Xem dashboard</a>
</div>

<p class="message">${resultMessage}</p>

<table>
    <thead>
    <tr>
        <th>STT</th>
        <th>Ma SV</th>
        <th>Ho ten</th>
        <th>Khoa</th>
        <th>Nam nhap hoc</th>
        <th>GPA</th>
        <th>Trang thai</th>
        <th>Chi tiet</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${students}" var="student" varStatus="loop">
        <tr>
            <td>${loop.index + 1}</td>
            <td>${student.studentCode}</td>
            <td>${student.fullName}</td>
            <td>${student.faculty}</td>
            <td>${student.enrollmentYear}</td>
            <td>${student.gpa}</td>
            <td>
                <c:choose>
                    <c:when test="${student.status eq 'Dang hoc'}">
                        <span class="status-dang-hoc">${student.status}</span>
                    </c:when>
                    <c:when test="${student.status eq 'Bao luu'}">
                        <span class="status-bao-luu">${student.status}</span>
                    </c:when>
                    <c:otherwise>
                        <span class="status-tot-nghiep">${student.status}</span>
                    </c:otherwise>
                </c:choose>
            </td>
            <td>
                <a href="${pageContext.request.contextPath}/students/detail?id=${student.id}">Xem</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
