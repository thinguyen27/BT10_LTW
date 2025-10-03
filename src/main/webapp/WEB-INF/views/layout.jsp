<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <meta charset="UTF-8"/>
    <title><sitemesh:title default="BookStore"/></title>
</head>
<body>
    <!-- Header -->
    <header>
        <h2>📚 BookStore_23110331</h2>
        <nav>
            <a href="${pageContext.request.contextPath}/books">Trang chủ</a> |
            <a href="${pageContext.request.contextPath}/books">Sản phẩm</a> |
            <a href="${pageContext.request.contextPath}/user/login">Đăng nhập</a> |
            <a href="${pageContext.request.contextPath}/admin">Quản trị</a>
        </nav>
    </header>

    <hr/>

    <!-- Nội dung -->
    <sitemesh:body/>

    <hr/>

    <!-- Footer -->
    <footer>
        <p>Sinh viên: Nguyễn Trần Quốc Thi - MSSV: 23110331 - Đề: 03</p>
    </footer>
</body>
</html>
