<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>24JZ0125 | ユーザー登録</title>
</head>
<body>
<jsp:include page="menu.jsp"></jsp:include>
<h1>ユーザー登録</h1>

<c:if test="${not empty msg}">
    <p style="font-weight:bold">${msg}</p>
 </c:if>

<form action="RegisterUser" method="post">
<label id="ID">Email:</label><input type="text" name="id"><br>
<label id="password">パスワード:</label><input type="password" name="pass"><br>
<label id="name">名前:</label><input type="text" name="name"><br>
<input type="submit" value="確認">
</form>
</body>
</html>