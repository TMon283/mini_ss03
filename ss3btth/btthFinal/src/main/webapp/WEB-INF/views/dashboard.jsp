<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>StudentHub - Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .card { border: 1px solid #ddd; padding: 16px; border-radius: 8px; max-width: 650px; }
        .item { margin: 12px 0; }
        ul { margin-top: 4px; }
    </style>
</head>
<body>
<h2>Dashboard tong quan</h2>
<div class="card">
    <div class="item"><b>Tong so sinh vien:</b> ${stats.totalStudents}</div>
    <div class="item">
        <b>GPA trung binh:</b>
        <fmt:formatNumber value="${stats.averageGpa}" maxFractionDigits="2" minFractionDigits="2"/>
    </div>
    <div class="item">
        <b>Thu khoa nhom:</b>
        ${stats.topStudent.fullName} (${stats.topStudent.studentCode}) - GPA ${stats.topStudent.gpa}
    </div>
    <div class="item">
        <b>Ty le theo trang thai:</b>
        <ul>
            <c:forEach items="${stats.statusPercentages}" var="entry">
                <li>
                    ${entry.key}:
                    <fmt:formatNumber value="${entry.value}" maxFractionDigits="2" minFractionDigits="2"/>%
                </li>
            </c:forEach>
        </ul>
    </div>
</div>
<p>
    <a href="${pageContext.request.contextPath}/students">Quay lai danh sach</a>
</p>
</body>
</html>
