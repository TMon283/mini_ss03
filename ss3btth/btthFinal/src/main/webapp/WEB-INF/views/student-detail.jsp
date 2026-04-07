<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>StudentHub - Chi tiet sinh vien</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; }
        .card { border: 1px solid #ddd; padding: 16px; width: 420px; border-radius: 8px; }
        .row { margin: 8px 0; }
        .label { font-weight: bold; width: 130px; display: inline-block; }
    </style>
</head>
<body>
<h2>Chi tiet sinh vien</h2>
<div class="card">
    <div class="row"><span class="label">ID:</span> ${student.id}</div>
    <div class="row"><span class="label">Ho ten:</span> ${student.fullName}</div>
    <div class="row"><span class="label">Ma SV:</span> ${student.studentCode}</div>
    <div class="row"><span class="label">Khoa:</span> ${student.faculty}</div>
    <div class="row"><span class="label">Nam nhap hoc:</span> ${student.enrollmentYear}</div>
    <div class="row"><span class="label">GPA:</span> ${student.gpa}</div>
    <div class="row"><span class="label">Trang thai:</span> ${student.status}</div>
</div>
<p>
    <a href="${pageContext.request.contextPath}/students">Quay lai danh sach</a>
</p>
</body>
</html>
