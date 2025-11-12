package com.edu.uptc.model;

import com.edu.uptc.enums.TypeRoom;
import com.edu.uptc.enums.Estado;

public class RoomHotel {

	private int roomNumber; 
	private TypeRoom typeOfRoom;
	private  Estado estado;
	private String employeeName;
	public RoomHotel(int roomNumber, TypeRoom typeOfRoom, Estado estado, String employeeName) {
		super();
		this.roomNumber = roomNumber;
		this.typeOfRoom = typeOfRoom;
		this.estado = estado;
		this.employeeName = employeeName;
	}
	public int getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}
	public TypeRoom getTypeOfRoom() {
		return typeOfRoom;
	}
	public void setTypeOfRoom(TypeRoom typeOfRoom) {
		this.typeOfRoom = typeOfRoom;
	}
	public Estado getEstado() {
		return estado;
	}
	public void setEstado(Estado estado) {
		this.estado = estado;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	@Override
	public String toString() {
		return "RoomHotel [roomNumber=" + roomNumber + ", typeOfRoom=" + typeOfRoom + ", estado=" + estado
				+ ", employeeName=" + employeeName + "]";
	}

	
	
}
