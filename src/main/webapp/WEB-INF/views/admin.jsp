<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <title>Trang Quản trị</title>
</head>
<body>
    <h2>Khu vực quản trị</h2>
    <p>Chào mừng <b>Admin</b>! Bạn có thể quản lý:</p>
    <ul>
        <li><a href="${pageContext.request.contextPath}/books">📚 Sách</a></li>
        <li><a href="${pageContext.request.contextPath}/authors">✍️ Tác giả</a></li>
        <li><a href="${pageContext.request.contextPath}/users">👤 Người dùng</a></li>
        <li><a href="${pageContext.request.contextPath}/ratings">⭐ Đánh giá</a></li>
    </ul>
</body>
</html>
