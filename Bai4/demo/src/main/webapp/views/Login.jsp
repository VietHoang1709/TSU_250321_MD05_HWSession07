<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/09
  Time: 10:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <%--@elvariable id="user" type=""--%>
    <form:form action="submitForm" method="post" modelAttribute="user">
        <form:input path="UserName" placeholder="Username"/>
        <form:errors path="UserName"/>
        <form:input path="UserEmail" placeholder="UserEmail"/>
        <form:errors path="UserEmail"/>
        <form:input path="UserPassword" placeholder="UserPassword"/>
        <form:errors path="UserPassword"/>
        <input type="submit" value="Send">
    </form:form>
</body>
</html>
