<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>24jz0125 | カート</title>
</head>
<body>
<jsp:include page="menu.jsp"></jsp:include>

<c:if test="${cartlist.size() > 0 }">
	<p>${cartlist.size() }種類の商品があります</p>
</c:if>
<c:if test="${empty cartlist}">
	<p>カートに商品がありません</p>
</c:if>
<hr>
<c:if test="${not empty cartlist}">
	<table border="1">
		<c:forEach var="item" items="${cartlist }">
			<tr>
			<td>${item.goods.goodsName }</td>
			<td>${item.goods.price }円</td>
			<td><img src="assets/img/${item.goods.image }" alt="${item.goods.goodsName }" width="50"></td>
			<td>${item.num }</td>
			<td>
				<a href="CartDeleteServlet?id=${ item.goods.id}">
				<button type="button">カートから削除</button></a>
			</td>
			</tr>
	</c:forEach>
	</table>
</c:if>
</body>
</html>