<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/07
  Time: 11:42
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form:form modelAttribute="user" method="post" action="addUser">
    <label>Name:</label>
    <form:input path="name"/><br/>
    <form:errors path="name" cssStyle="color: red"/>
    <label>Age:</label>
    <form:input path="age"/><br/>
    <form:errors path="age" cssStyle="color: red"/>
    <label>Address:</label>
    <form:input path="address"/><br/>
    <form:errors path="address" cssStyle="color: red"/>
    <input type="submit" value="Submit"/>
</form:form>
</body>
</html>
