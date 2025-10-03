<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Danh sách Sách</title>
</head>
<body>
<h2>Danh sách Sách</h2>

<ul>
    <c:forEach var="b" items="${books}">
        <li>
            <a href="${pageContext.request.contextPath}/books/${b.bookid}">
                ${b.title}
            </a> - ${b.publisher} - ${b.price}$
        </li>
    </c:forEach>
</ul>

<br/>
<a href="${pageContext.request.contextPath}/books/new">+ Thêm sách</a>

</body>
</html>
