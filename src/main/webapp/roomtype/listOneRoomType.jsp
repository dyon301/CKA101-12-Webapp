<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.roomtype.model.*"%>

<html>
<head>
<title>房型資料 - listOneRoomType.jsp</title>

<style>
  table#table-1 {
	background-color: #CCCCFF;
    border: 2px solid black;
    text-align: center;
  }
  table#table-1 h4 {
    color: red;
    display: block;
    margin-bottom: 1px;
  }
  h4 {
    color: blue;
    display: inline;
  }
</style>

<style>
  table {
	width: 750px; /* 稍微拓寬以便舒適閱讀內容 */
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
  }
  table, th, td {
    border: 1px solid #CCCCFF;
  }
  th, td {
    padding: 6px;
    text-align: center;
  }
</style>

</head>
<body bgcolor='white'>

<h4>此頁採用 EL 的寫法取值:</h4>
<table id="table-1">
	<tr><td>
		 <h3>房型資料 - listOneRoomType.jsp</h3>
		 <h4><a href="select_page.jsp"><img src="images/back1.gif" width="100" height="32" border="0">回首頁</a></h4>
	</td></tr>
</table>

<table>
	<tr>
		<th>房型編號</th>
		<th>房型名稱</th>
		<th>房型數量</th>
		<th>房型內容說明</th>
		<th>房型狀態</th>
		<th>房型價格</th>
	</tr>
	<tr>
		<td>${roomTypeVO.roomTypeId}</td>
		<td>${roomTypeVO.roomTypeName}</td>
		<td>${roomTypeVO.roomTypeAmount}</td>
		<td style="text-align: left;">${roomTypeVO.roomTypeContent}</td>
		<td>
			<c:choose>
				<c:when test="${roomTypeVO.roomTypeStatus}">
					<font color="green">上架</font>
				</c:when>
				<c:otherwise>
					<font color="red">下架</font>
				</c:otherwise>
			</c:choose>
		</td>
		<td>$${roomTypeVO.roomTypePrice}</td>
	</tr>
</table>

</body>
</html>