<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.*"%>
<%@ page import="com.roomtype.model.*"%>
<%-- 此頁練習採用 EL 的寫法取值 --%>

<%
    // ⭕ 1. 翻新：初始化房型 Service 並撈取所有房型放進 pageContext
    RoomTypeService roomTypeSvc = new RoomTypeService();
    List<RoomTypeVO> list = roomTypeSvc.getAll();
    pageContext.setAttribute("list", list);
%>

<html>
<head>
<title>所有房型資料 - listAllRoomType.jsp</title>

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
	width: 900px; /* 稍微拉寬一點以容納內容說明 */
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
  }
  table, th, td {
    border: 1px solid #CCCCFF;
  }
  th, td {
    padding: 5px;
    text-align: center;
  }
</style>

</head>
<body bgcolor='white'>

<h4>此頁練習採用 EL 的寫法取值:</h4>
<table id="table-1">
	<tr><td>
		 <h3>所有房型資料 - listAllRoomType.jsp</h3>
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
		<th>修改</th>
		<th>刪除</th>
	</tr>
	
	<%@ include file="page1.file" %> 
	
	<c:forEach var="roomTypeVO" items="${list}" begin="<%=pageIndex%>" end="<%=pageIndex+rowsPerPage-1%>">
		
		<tr>
			<td>${roomTypeVO.roomTypeId}</td>
			<td>${roomTypeVO.roomTypeName}</td>
			<td>${roomTypeVO.roomTypeAmount}</td>
			<td style="text-align: left; max-width: 300px;">${roomTypeVO.roomTypeContent}</td>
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
			
			<td>
			  <FORM METHOD="post" ACTION="<%=request.getContextPath()%>/roomtype/roomtype.do" style="margin-bottom: 0px;">
			     <input type="submit" value="修改">
			     <input type="hidden" name="roomTypeId" value="${roomTypeVO.roomTypeId}">
			     <input type="hidden" name="action"	value="getOne_For_Update"></FORM>
			</td>
			
			<td>
			  <FORM METHOD="post" ACTION="<%=request.getContextPath()%>/roomtype/roomtype.do" style="margin-bottom: 0px;">
			     <input type="submit" value="刪除">
			     <input type="hidden" name="roomTypeId" value="${roomTypeVO.roomTypeId}">
			     <input type="hidden" name="action" value="delete"></FORM>
			</td>
		</tr>
	</c:forEach>
</table>

<%@ include file="page2.file" %>

</body>
</html>