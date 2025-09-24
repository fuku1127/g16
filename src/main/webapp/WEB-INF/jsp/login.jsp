<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>24jz0125 MyApp</title>
</head>
<body>
<jsp:include page="menu.jsp"></jsp:include>

<h1 style="border-bottom: solid 2px #c0c0c0; padding: 20px 0;">ログイン</h1>

<form action="Login" method="POST">
    <label for="email">EMail</label>
    <input type="text" id="email" name="email" value="${param.email}"><br><br>

    <label for="password">パスワード</label>
    <input type="password" id="password" name="password"><br><br>

    <input type="submit" value="ログイン">
</form>

<c:if test="${not empty errorMsg}">
    <p style="color:red">${errorMsg}</p>
</c:if>

</body>
</html>