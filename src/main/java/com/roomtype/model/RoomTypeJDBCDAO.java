package com.roomtype.model;

import java.util.*;
import java.sql.*;

public class RoomTypeJDBCDAO implements RoomTypeDAO_interface {
	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/thestar?serverTimezone=Asia/Taipei";
	String userid = "root";
	String passwd = "123456";

	private static final String INSERT_STMT = 
	    "INSERT INTO ROOM_TYPE (ROOM_TYPE_NAME, ROOM_TYPE_AMOUNT, ROOM_TYPE_CONTENT, ROOM_TYPE_STATUS, ROOM_TYPE_PRICE)"+ " VALUES (?, ?, ?, ?, ?)";
	private static final String GET_ALL_STMT = 
	    "SELECT ROOM_TYPE_ID, ROOM_TYPE_NAME, ROOM_TYPE_AMOUNT, ROOM_TYPE_CONTENT, ROOM_TYPE_STATUS, ROOM_TYPE_PRICE FROM ROOM_TYPE ORDER BY ROOM_TYPE_ID";
	private static final String GET_ONE_STMT = 
	    "SELECT ROOM_TYPE_ID, ROOM_TYPE_NAME, ROOM_TYPE_AMOUNT, ROOM_TYPE_CONTENT, ROOM_TYPE_STATUS, ROOM_TYPE_PRICE FROM ROOM_TYPE WHERE ROOM_TYPE_ID = ?";
	private static final String DELETE = 
	    "DELETE FROM ROOM_TYPE WHERE ROOM_TYPE_ID = ?";
	private static final String UPDATE = 
	    "UPDATE ROOM_TYPE SET ROOM_TYPE_NAME=?, ROOM_TYPE_AMOUNT=?, ROOM_TYPE_CONTENT=?, ROOM_TYPE_STATUS=?, ROOM_TYPE_PRICE=? WHERE ROOM_TYPE_ID = ?";

	@Override
	public void insert(RoomTypeVO roomTypeVO) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(INSERT_STMT);

			pstmt.setString(1, roomTypeVO.getRoomTypeName());
			pstmt.setInt(2, roomTypeVO.getRoomTypeAmount());
			pstmt.setString(3, roomTypeVO.getRoomTypeContent());
			pstmt.setBoolean(4, roomTypeVO.getRoomTypeStatus());
			pstmt.setInt(5, roomTypeVO.getRoomTypePrice());

			pstmt.executeUpdate();

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

	}

	@Override
	public void update(RoomTypeVO roomTypeVO) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(UPDATE);

			pstmt.setString(1, roomTypeVO.getRoomTypeName());
			pstmt.setInt(2, roomTypeVO.getRoomTypeAmount());
			pstmt.setString(3, roomTypeVO.getRoomTypeContent());
			pstmt.setBoolean(4, roomTypeVO.getRoomTypeStatus());
			pstmt.setInt(5, roomTypeVO.getRoomTypePrice());
			pstmt.setInt(6, roomTypeVO.getRoomTypeId());

			pstmt.executeUpdate();

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

	}

	@Override
	public void delete(Integer roomTypeId) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(DELETE);

			pstmt.setInt(1, roomTypeId);

			pstmt.executeUpdate();

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

	}

	@Override
	public RoomTypeVO findByPrimaryKey(Integer roomTypeId) {

		RoomTypeVO roomTypeVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ONE_STMT);

			pstmt.setInt(1, roomTypeId);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				// empVo 也稱為 Domain objects
				
				roomTypeVO = new RoomTypeVO();
				
				roomTypeVO.setRoomTypeId(rs.getInt("ROOM_TYPE_ID"));
				roomTypeVO.setRoomTypeName(rs.getString("ROOM_TYPE_NAME"));
				roomTypeVO.setRoomTypeAmount(rs.getInt("ROOM_TYPE_AMOUNT"));
				roomTypeVO.setRoomTypeContent(rs.getString("ROOM_TYPE_CONTENT"));
				roomTypeVO.setRoomTypeStatus(rs.getBoolean("ROOM_TYPE_STATUS"));
				roomTypeVO.setRoomTypePrice(rs.getInt("ROOM_TYPE_PRICE"));
			}

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
		return roomTypeVO;
	}

	@Override
	public List<RoomTypeVO> getAll() {
		List<RoomTypeVO> list = new ArrayList<RoomTypeVO>();
		RoomTypeVO roomTypeVO = null;

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {

			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ALL_STMT);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				// empVO 也稱為 Domain objects
				
				roomTypeVO = new RoomTypeVO();
				
				roomTypeVO.setRoomTypeId(rs.getInt("ROOM_TYPE_ID"));
				roomTypeVO.setRoomTypeName(rs.getString("ROOM_TYPE_NAME"));
				roomTypeVO.setRoomTypeAmount(rs.getInt("ROOM_TYPE_AMOUNT"));
				roomTypeVO.setRoomTypeContent(rs.getString("ROOM_TYPE_CONTENT"));
				roomTypeVO.setRoomTypeStatus(rs.getBoolean("ROOM_TYPE_STATUS"));
				roomTypeVO.setRoomTypePrice(rs.getInt("ROOM_TYPE_PRICE"));
				
				list.add(roomTypeVO); // Store the row in the list
			}

			// Handle any driver errors
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. "
					+ e.getMessage());
			// Handle any SQL errors
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. "
					+ se.getMessage());
			// Clean up JDBC resources
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
		return list;
	}


//	public static void main(String[] args) {
//
//		RoomTypeJDBCDAO dao = new RoomTypeJDBCDAO();

		// 新增
//		EmpVO empVO1 = new EmpVO();
//		empVO1.setEname("吳永志1");
//		empVO1.setJob("MANAGER");
//		empVO1.setHiredate(java.sql.Date.valueOf("2005-01-01"));
//		empVO1.setSal(Double.valueOf(50000));
//		empVO1.setComm(Double.valueOf(500));
//		empVO1.setDeptno(10);
//		dao.insert(empVO1);

		// 修改
//		EmpVO empVO2 = new EmpVO();
//		empVO2.setEmpno(7001);
//		empVO2.setEname("吳永志2");
//		empVO2.setJob("MANAGER2");
//		empVO2.setHiredate(java.sql.Date.valueOf("2002-01-01"));
//		empVO2.setSal(Double.valueOf(20000));
//		empVO2.setComm(Double.valueOf(200));
//		empVO2.setDeptno(20);
//		dao.update(empVO2);

		// 刪除
//		dao.delete(7014);

		// 查詢
//		EmpVO empVO3 = dao.findByPrimaryKey(7001);
//		System.out.print(empVO3.getEmpno() + ",");
//		System.out.print(empVO3.getEname() + ",");
//		System.out.print(empVO3.getJob() + ",");
//		System.out.print(empVO3.getHiredate() + ",");
//		System.out.print(empVO3.getSal() + ",");
//		System.out.print(empVO3.getComm() + ",");
//		System.out.println(empVO3.getDeptno());
//		System.out.println("---------------------");

		// 查詢
//		List<RoomTypeVO> list = dao.getAll();
//		for (RoomTypeVO aEmp : list) {
//			System.out.print(aEmp.getEmpno() + ",");
//			System.out.print(aEmp.getEname() + ",");
//			System.out.print(aEmp.getJob() + ",");
//			System.out.print(aEmp.getHiredate() + ",");
//			System.out.print(aEmp.getSal() + ",");
//			System.out.print(aEmp.getComm() + ",");
//			System.out.print(aEmp.getDeptno());
//			System.out.println();
//		}
//	}
}