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
<c:choose>
    <c:when test="${not empty sessionScope.loginUser}">
    	<a href="/MyApp/index.jsp">トップ</a>
        <a href="ListServlet">商品</a>
        <a href="CartAddServlet">カート</a>
        <a href="MyPage">マイページ</a>
        <a href="Logout">ログアウト</a>
    </c:when>
    <c:otherwise>
        <a href="Login">ログイン</a>
        <a href="RegisterUser">ユーザー登録</a>
    </c:otherwise>
</c:choose>

<hr>
</body>
</html>