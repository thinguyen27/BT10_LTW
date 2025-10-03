<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Đăng nhập</title>
</head>
<body>
<h2>Đăng nhập</h2>

<form action="${pageContext.request.contextPath}/user/login" method="post">
    Email: <input type="text" name="email"/><br/>
    Mật khẩu: <input type="password" name="password"/><br/>
    <button type="submit">Đăng nhập</button>
</form>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<!-- Link sang đăng ký -->
<p>Bạn chưa có tài khoản? 
    <a href="${pageContext.request.contextPath}/user/register">Đăng ký ngay</a>
</p>

</body>
</html>
