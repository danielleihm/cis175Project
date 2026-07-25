<%@page contentType="text/html"%>
<%@page pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Available Pets</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h1>Available Pets</h1>

<table border="1">

<tr>
    <th>Breed</th>
    <th>Color</th>
    <th>Size</th>
    <th>Price</th>
</tr>

<c:forEach var="pet" items="${pets}">

<tr>

<td>${pet.breed}</td>
<td>${pet.color}</td>
<td>${pet.size}</td>
<td>$<fmt:formatNumber value="${pet.adoptionPrice}" pattern="0.00"/></td>

</tr>

</c:forEach>

</table>

</body>
</html>