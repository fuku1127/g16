<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="model.Fortune" %>
<%
Fortune fortune = (Fortune)request.getAttribute("fortune");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>スッキリ占い</title>
</head>
<body>
<jsp:include page="menu.jsp"></jsp:include>
<h1>スッキリ占い</h1>
<p>
<%= fortune.getName() %>さんの <%= fortune.getToday() %> の運勢は
</p>
<p>
<%= fortune.getLuck() %>です
</p>
</body>
</html>