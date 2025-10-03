<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Đăng ký</title>
</head>
<body>
<h2>Đăng ký tài khoản</h2>

<form action="${pageContext.request.contextPath}/user/register" method="post">
    Email: <input type="text" name="email"/><br/>
    Họ tên: <input type="text" name="fullname"/><br/>
    Số điện thoại: <input type="text" name="phone"/><br/>
    Mật khẩu: <input type="password" name="passwd"/><br/>
    <button type="submit">Đăng ký</button>
</form>

<!-- Link quay lại đăng nhập -->
<p>Đã có tài khoản?
    <a href="${pageContext.request.contextPath}/user/login">Đăng nhập ngay</a>
</p>

</body>
</html>
