package com.roomtype.model;
import java.sql.Date;

public class RoomTypeVO implements java.io.Serializable{
	private Integer roomTypeId;
	private String roomTypeName;
	private Integer roomTypeAmount;
	private String roomTypeContent;
	private Boolean roomTypeStatus;
	private Integer roomTypePrice;
	
	public RoomTypeVO() {
		super();
	}
	
	public Integer getRoomTypeId() {
		return roomTypeId;
	}

	public void setRoomTypeId(Integer roomTypeId) {
		this.roomTypeId = roomTypeId;
	}

	public String getRoomTypeName() {
		return roomTypeName;
	}

	public void setRoomTypeName(String roomTypeName) {
		this.roomTypeName = roomTypeName;
	}

	public Integer getRoomTypeAmount() {
		return roomTypeAmount;
	}

	public void setRoomTypeAmount(Integer roomTypeAmount) {
		this.roomTypeAmount = roomTypeAmount;
	}

	public String getRoomTypeContent() {
		return roomTypeContent;
	}

	public void setRoomTypeContent(String roomTypeContent) {
		this.roomTypeContent = roomTypeContent;
	}

	public Boolean getRoomTypeStatus() {
		return roomTypeStatus;
	}

	public void setRoomTypeStatus(Boolean roomTypeStatus) {
		this.roomTypeStatus = roomTypeStatus;
	}

	public Integer getRoomTypePrice() {
		return roomTypePrice;
	}

	public void setRoomTypePrice(Integer roomTypePrice) {
		this.roomTypePrice = roomTypePrice;
	}
}
