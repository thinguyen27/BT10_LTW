<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head><title>Chi tiết sách</title></head>
<body>
<h2>${book.title}</h2>
<p><b>ISBN:</b> ${book.isbn}</p>
<p><b>Publisher:</b> ${book.publisher}</p>
<p><b>Giá:</b> ${book.price}$</p>
<p><b>Mô tả:</b> ${book.description}</p>

<a href="/books">Quay lại danh sách</a>
</body>
</html>
