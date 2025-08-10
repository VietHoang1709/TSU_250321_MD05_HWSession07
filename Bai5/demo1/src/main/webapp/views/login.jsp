<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/09
  Time: 11:43
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <form:form action="submitAccount" method="post" modelAttribute="account">
        <form:input path="name"/>
        <form:errors path="name"/>
        <form:input path="password"/>
        <form:errors path="password"/>
        <form:input path="email"/>
        <form:errors path="email"/>
        <input type="submit" value="Send">
    </form:form>
</body>
</html>
