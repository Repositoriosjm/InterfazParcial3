package com.edu.uptc.model;

import java.time.LocalDateTime;

public class Reservation {

	private String reservationCode;
	private LocalDateTime entryDate;
	private LocalDateTime departure;
	private String customerName;
	private int numberRoom;
	private boolean deleted;
	public Reservation(String reservationCode, LocalDateTime entryDate, LocalDateTime departure, String customerName,
			int numberRoom, boolean deleted) {
		super();
		this.reservationCode = reservationCode;
		this.entryDate = entryDate;
		this.departure = departure;
		this.customerName = customerName;
		this.numberRoom = numberRoom;
		this.deleted = deleted;
	}
	public String getReservationCode() {
		return reservationCode;
	}
	public void setReservationCode(String reservationCode) {
		this.reservationCode = reservationCode;
	}
	public LocalDateTime getEntryDate() {
		return entryDate;
	}
	public void setEntryDate(LocalDateTime entryDate) {
		this.entryDate = entryDate;
	}
	public LocalDateTime getDeparture() {
		return departure;
	}
	public void setDeparture(LocalDateTime departure) {
		this.departure = departure;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	
	public int getNumberRoom() {
		return numberRoom;
	}
	public void setNumberRoom(int numberRoom) {
		this.numberRoom = numberRoom;
	}
	public boolean isDeleted() {
		return deleted;
	}
	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
	@Override
	public String toString() {
		return "Reservation [reservationCode=" + reservationCode + ", entryDate=" + entryDate + ", departure="
				+ departure + ", customerName=" + customerName + ", numberRoom=" + numberRoom + ", deleted=" + deleted
				+ "]";
	}
	

	
	
	
	
	
	
}


