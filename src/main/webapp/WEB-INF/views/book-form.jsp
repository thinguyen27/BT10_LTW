<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Thêm/Sửa Sách</title>
</head>
<body>
<h2>Thêm hoặc sửa sách</h2>

<form action="${pageContext.request.contextPath}/books/save" method="post">
    <input type="hidden" name="bookid" value="${book.bookid}"/>

    <label>Tiêu đề:</label>
    <input type="text" name="title" value="${book.title}"/><br/>

    <label>ISBN:</label>
    <input type="text" name="isbn" value="${book.isbn}"/><br/>

    <label>Publisher:</label>
    <input type="text" name="publisher" value="${book.publisher}"/><br/>

    <label>Giá:</label>
    <input type="text" name="price" value="${book.price}"/><br/>

    <label>Số lượng:</label>
    <input type="text" name="quantity" value="${book.quantity}"/><br/>

    <button type="submit">💾 Lưu</button>
    <a href="${pageContext.request.contextPath}/books">Quay lại danh sách</a>
</form>

</body>
</html>
