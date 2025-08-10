<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/07
  Time: 21:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Product Form</title>
</head>
<body>
    <c:forEach items="${products}" var="product">
        <p>${product.productName}</p>
        <p>${product.productPrice}</p>
        <p>${product.description}</p>
        <br/>
    </c:forEach>
</body>
</html>
