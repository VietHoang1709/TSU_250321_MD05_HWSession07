<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/10
  Time: 17:05
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<body>
<h2>Nhập thông tin</h2>
<form:form action="form" method="post" modelAttribute="userForm">
    <div>
        <form:label path="name">Tên:</form:label>
        <form:input path="name"/>
        <form:errors path="name" cssClass="error"/>
    </div>
    <div>
        <form:label path="phoneNumber">Số điện thoại:</form:label>
        <form:input path="phoneNumber"/>
        <form:errors path="phoneNumber" cssClass="error"/>
    </div>
    <input type="submit" value="Gửi"/>
</form:form>
</body>
</html>

