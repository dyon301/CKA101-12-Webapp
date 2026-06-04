package com.roomtype.controller;

import java.io.*;
import java.util.*;

import com.roomtype.model.*;

import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class RoomTypeServlet extends HttpServlet {

	public void doGet(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {

		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");
		
		
		if ("getOne_For_Display".equals(action)) { // 來自select_page.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);

				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/
				String str = req.getParameter("roomTypeId");
				if (str == null || (str.trim()).length() == 0) {
					errorMsgs.add("請輸入房型編號");
				}
				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req
							.getRequestDispatcher("/roomtype/select_page.jsp");
					failureView.forward(req, res);
					return;//程式中斷
				}
				
				Integer roomTypeId = null;
				try {
					roomTypeId = Integer.valueOf(str);
				} catch (Exception e) {
					errorMsgs.add("房型編號格式不正確");
				}
				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req
							.getRequestDispatcher("/roomtype/select_page.jsp");
					failureView.forward(req, res);
					return;//程式中斷
				}
				
				/***************************2.開始查詢資料*****************************************/
				RoomTypeService roomTypeSvc = new RoomTypeService();
				RoomTypeVO roomTypeVO = roomTypeSvc.getOneRoomType(roomTypeId);
				if (roomTypeVO == null) {
					errorMsgs.add("查無資料");
				}
				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
					RequestDispatcher failureView = req
							.getRequestDispatcher("/roomtype/select_page.jsp");
					failureView.forward(req, res);
					return;//程式中斷
				}
				
				/***************************3.查詢完成,準備轉交(Send the Success view)*************/
				req.setAttribute("roomTypeVO", roomTypeVO); // 資料庫取出的empVO物件,存入req
				String url = "/roomtype/listOneRoomType.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url); // 成功轉交 listOneEmp.jsp
				successView.forward(req, res);
		}
		
		
		if ("getOne_For_Update".equals(action)) { // 來自listAllEmp.jsp的請求

			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
			
				/***************************1.接收請求參數****************************************/
				Integer roomTypeId = Integer.valueOf(req.getParameter("roomTypeId"));
				
				/***************************2.開始查詢資料****************************************/
				RoomTypeService roomTypeSvc = new RoomTypeService();
				RoomTypeVO roomTypeVO = roomTypeSvc.getOneRoomType(roomTypeId);
								
				/***************************3.查詢完成,準備轉交(Send the Success view)************/
				req.setAttribute("roomTypeVO", roomTypeVO);         // 資料庫取出的empVO物件,存入req
				String url = "/roomtype/update_roomtype_input.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);// 成功轉交 update_emp_input.jsp
				successView.forward(req, res);
		}
		
		
		if ("update".equals(action)) { // 來自update_emp_input.jsp的請求
			
			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
		
				/***************************1.接收請求參數 - 輸入格式的錯誤處理**********************/
Integer roomTypeId = Integer.valueOf(req.getParameter("roomTypeId").trim());
				
String roomTypeName = req.getParameter("roomTypeName");
				String enameReg = "^[(\u4e00-\u9fa5)(a-zA-Z0-9_)]{2,10}$";
				if (roomTypeName == null || roomTypeName.trim().length() == 0) {
					errorMsgs.add("房型名稱: 請勿空白");
				} else if(!roomTypeName.trim().matches(enameReg)) { //以下練習正則(規)表示式(regular-expression)
					errorMsgs.add("房型名稱: 只能是中、英文字母、數字和_ , 且長度必需在2到10之間");
	            }
				
				Integer roomTypeAmount = null;
				try {
					roomTypeAmount = Integer.valueOf(req.getParameter("roomTypeAmount").trim());
				} catch (NumberFormatException e) {
					roomTypeAmount = 0;
					errorMsgs.add("房型數量請填數字.");
				}
				
				String roomTypeContent = req.getParameter("roomTypeContent").trim();
				if (roomTypeContent == null || roomTypeContent.trim().length() == 0) {
					errorMsgs.add("房型內容說明請勿空白");
				}	
				
				Boolean roomTypeStatus = null;
				try {
					roomTypeStatus = Boolean.valueOf(req.getParameter("roomTypeStatus").trim());
				} catch (Exception e) {
					roomTypeStatus = false;
					errorMsgs.add("請選擇房型狀態.");
				}

				Integer roomTypePrice = null;
				try {
					roomTypePrice = Integer.valueOf(req.getParameter("roomTypePrice").trim());
				} catch (NumberFormatException e) {
					roomTypePrice = 0;
					errorMsgs.add("房型價格請填數字.");
				}


				RoomTypeVO roomTypeVO = new RoomTypeVO();
				roomTypeVO.setRoomTypeId(roomTypeId);
				roomTypeVO.setRoomTypeName(roomTypeName);
				roomTypeVO.setRoomTypeAmount(roomTypeAmount);
				roomTypeVO.setRoomTypeContent(roomTypeContent);
				roomTypeVO.setRoomTypeStatus(roomTypeStatus);
				roomTypeVO.setRoomTypePrice(roomTypePrice);

				// Send the use back to the form, if there were errors
				if (!errorMsgs.isEmpty()) {
req.setAttribute("roomTypeVO", roomTypeVO); // 含有輸入格式錯誤的empVO物件,也存入req
					RequestDispatcher failureView = req
							.getRequestDispatcher("/roomtype/update_roomtype_input.jsp");
					failureView.forward(req, res);
					return; //程式中斷
				}
				
				/***************************2.開始修改資料*****************************************/
				RoomTypeService roomTypeSvc = new RoomTypeService();
				roomTypeVO = roomTypeSvc.updateRoomType(roomTypeId, roomTypeName, roomTypeAmount, roomTypeContent, roomTypeStatus, roomTypePrice);				
				/***************************3.修改完成,準備轉交(Send the Success view)*************/
				req.setAttribute("roomTypeVO", roomTypeVO); // 資料庫update成功後,正確的的empVO物件,存入req
				String url = "/roomtype/listOneRoomType.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url); // 修改成功後,轉交listOneEmp.jsp
				successView.forward(req, res);
		}

        if ("insert".equals(action)) { // 來自addEmp.jsp的請求  
			
			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);

				/***********************1.接收請求參數 - 輸入格式的錯誤處理*************************/
String roomTypeName = req.getParameter("roomTypeName");
				String nameReg = "^[(\u4e00-\u9fa5)(a-zA-Z0-9_)]{2,10}$";
				if (roomTypeName == null || roomTypeName.trim().length() == 0) {
					errorMsgs.add("房型名稱: 請勿空白");
				} else if(!roomTypeName.trim().matches(nameReg)) { //以下練習正則(規)表示式(regular-expression)
					errorMsgs.add("房型名稱: 只能是中、英文字母、數字和_ , 且長度必需在2到10之間");
	            }
				
				Integer roomTypeAmount = null;
				try {
					roomTypeAmount = Integer.valueOf(req.getParameter("roomTypeAmount").trim());
				} catch (NumberFormatException e) {
					roomTypeAmount = 0;
					errorMsgs.add("房型數量請填數字.");
				}
				
				String roomTypeContent = req.getParameter("roomTypeContent").trim();
				if (roomTypeContent == null || roomTypeContent.trim().length() == 0) {
					errorMsgs.add("房型內容說明請勿空白");
				}	
				
				Boolean roomTypeStatus = null;
				try {
					roomTypeStatus = Boolean.valueOf(req.getParameter("roomTypeStatus").trim());
				} catch (Exception e) {
					roomTypeStatus = false;
					errorMsgs.add("請選擇房型狀態.");
				}

				Integer roomTypePrice = null;
				try {
					roomTypePrice = Integer.valueOf(req.getParameter("roomTypePrice").trim());
				} catch (NumberFormatException e) {
					roomTypePrice = 0;
					errorMsgs.add("房型價格請填數字.");
				}

				RoomTypeVO roomTypeVO = new RoomTypeVO();
				roomTypeVO.setRoomTypeName(roomTypeName);
				roomTypeVO.setRoomTypeAmount(roomTypeAmount);
				roomTypeVO.setRoomTypeContent(roomTypeContent);
				roomTypeVO.setRoomTypeStatus(roomTypeStatus);
				roomTypeVO.setRoomTypePrice(roomTypePrice);

				if (!errorMsgs.isEmpty()) {
					req.setAttribute("roomTypeVO", roomTypeVO); 
					RequestDispatcher failureView = req.getRequestDispatcher("/roomtype/addRoomType.jsp");
					failureView.forward(req, res);
					return;
				}
				
				/***************************2.開始新增資料***************************************/
				RoomTypeService roomTypeSvc = new RoomTypeService();
				roomTypeVO = roomTypeSvc.addRoomType(roomTypeName, roomTypeAmount, roomTypeContent, roomTypeStatus, roomTypePrice);				
				/***************************3.新增完成,準備轉交(Send the Success view)***********/
				String url = "/roomtype/listAllRoomType.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url); // 新增成功後轉交listAllEmp.jsp
				successView.forward(req, res);				
		}
		
		
		if ("delete".equals(action)) { // 來自listAllEmp.jsp

			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
	
				/***************************1.接收請求參數***************************************/
				Integer roomTypeId = Integer.valueOf(req.getParameter("roomTypeId"));
				
				/***************************2.開始刪除資料***************************************/
				RoomTypeService roomTypeSvc = new RoomTypeService();
				roomTypeSvc.deleteRoomType(roomTypeId);
				
				/***************************3.刪除完成,準備轉交(Send the Success view)***********/								
				String url = "/roomtype/listAllRoomType.jsp";
				RequestDispatcher successView = req.getRequestDispatcher(url);// 刪除成功後,轉交回送出刪除的來源網頁
				successView.forward(req, res);
		}
	}
}
