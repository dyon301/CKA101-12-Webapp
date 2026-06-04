<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.roomtype.model.*"%>

<%
	// 當 Servlet 發現輸入格式有誤時，會把剛才填的 roomTypeVO 丟回來，這裡負責接住並回填
	RoomTypeVO roomTypeVO = (RoomTypeVO) request.getAttribute("roomTypeVO");
%>

<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
<title>房型資料新增 - addRoomType.jsp</title>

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
	width: 500px;
	background-color: white;
	margin-top: 1px;
	margin-bottom: 1px;
  }
  table, th, td {
    border: 0px solid #CCCCFF;
  }
  th, td {
    padding: 5px; /* 稍微放大間距比較美觀 */
  }
</style>

</head>
<body bgcolor='white'>

<table id="table-1">
	<tr><td>
		 <h3>房型資料新增 - addRoomType.jsp</h3></td><td>
		 <h4><a href="select_page.jsp"><img src="images/tomcat.png" width="100" height="100" border="0">回房型首頁</a></h4>
	</td></tr>
</table>

<h3>資料新增:</h3>

<%-- 錯誤表列：若 Servlet 有傳回 errorMsgs，會在這裡條列印出紅字 --%>
<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
		<c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

<FORM METHOD="post" ACTION="<%=request.getContextPath()%>/roomtype/roomtype.do" name="form1">
<table>
	
	<tr>
		<td>房型名稱:</td>
		<td>
			<input type="TEXT" name="roomTypeName" 
				   value="<%= (roomTypeVO==null)? "請輸入房型名稱..." : roomTypeVO.getRoomTypeName()%>" size="45"/>
		</td>
	</tr>
	<tr>
		<td>房型數量:</td>
		<td>
			<input type="TEXT" name="roomTypeAmount"   
				   value="<%= (roomTypeVO==null)? "1" : roomTypeVO.getRoomTypeAmount()%>" size="45"/>
		</td>
	</tr>
	<tr>
		<td>房型內容說明:</td>
		<td>
			<textarea name="roomTypeContent" rows="4" cols="44"><%= (roomTypeVO==null)? "填寫房間設備與介紹..." : roomTypeVO.getRoomTypeContent()%></textarea>
		</td>
	</tr>
	<tr>
		<td>房型狀態:</td>
		<td>
			<select name="roomTypeStatus" size="1">
				<option value="true" <%= (roomTypeVO!=null && roomTypeVO.getRoomTypeStatus())? "selected":"" %>>上架</option>
				<option value="false" <%= (roomTypeVO!=null && !roomTypeVO.getRoomTypeStatus())? "selected":"" %>>下架</option>
			</select>
		</td>
	</tr>
	<tr>
		<td>房型價格:</td>
		<td>
			<input type="TEXT" name="roomTypePrice"  
				   value="<%= (roomTypeVO==null)? "3500" : roomTypeVO.getRoomTypePrice()%>" size="45"/>
		</td>
	</tr>

</table>
<br>
<input type="hidden" name="action" value="insert">
<input type="submit" value="送出新增"></FORM>

</body>
</html>