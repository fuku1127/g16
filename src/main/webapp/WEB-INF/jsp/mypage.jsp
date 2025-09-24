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

<c:if test="${not empty sessionScope.loginUser}">
    <h1>${sessionScope.loginUser.name} さんのマイページ</h1>
    <a href="UranaiServlet">今日の運勢</a>
</c:if>

</body>
</html>