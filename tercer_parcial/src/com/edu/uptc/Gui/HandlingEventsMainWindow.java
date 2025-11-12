package com.edu.uptc.Gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import com.edu.uptc.enums.*;

public class HandlingEventsMainWindow implements ActionListener {
	
	public static final String CREATE_ROOM = "CREATE_ROOM";
	public static final String SEE_ROOMS = "SEE_ROOMS";
	
	public static final String CREATE_RESERVATION = "CREATE_RESERVATION";
	public static final String SEE_RESERVATIONS = "SEE_RESERVATIONS";
	public static final String DELETE_RESERVATION = "DELETE_RESERVATION";
	public static final String UPDATE_RESERVATION = "UPDATE_RESERVATION";
	
	public static final String EXIT = "EXIT";
	
	private MainWindow mainwindow;
	
	public HandlingEventsMainWindow() {}

	public HandlingEventsMainWindow(MainWindow mainwindow) {
		this.mainwindow = mainwindow;
	}

	@Override
	public void actionPerformed(ActionEvent e) {

		switch(e.getActionCommand()) {

			case SEE_RESERVATIONS:
				this.mainwindow.getPanelMiddleMainWindow().showReservationsTable();
				this.loadInfoTable(ETypeFile.JSON2);
				break;

			case SEE_ROOMS:
				this.mainwindow.getPanelMiddleMainWindow().showRoomTable();
				this.loadInfoTable(ETypeFile.JSON);
				break;

			case CREATE_ROOM:
				this.mainwindow.getAddRoom().setVisible(true);
				break;

			case CREATE_RESERVATION:
				this.mainwindow.getAddReservation().setVisible(true);
				break;

			case UPDATE_RESERVATION:
				this.mainwindow.getUpdateReservation().setVisible(true);
				break;

			case DELETE_RESERVATION:
				this.mainwindow.getDeleteReservation().setVisible(true);
				break;

			case EXIT:
			    JOptionPane.showMessageDialog(null, 
			        "Thank you for using the hotel´s services. See you later", "Goodbye", JOptionPane.INFORMATION_MESSAGE);

			    if (this.mainwindow.getAddRoom() != null) this.mainwindow.getAddRoom().dispose();
			    if (this.mainwindow.getAddReservation() != null) this.mainwindow.getAddReservation().dispose();
			    if (this.mainwindow.getUpdateReservation() != null) this.mainwindow.getUpdateReservation().dispose();
			    if (this.mainwindow.getDeleteReservation() != null) this.mainwindow.getDeleteReservation().dispose();

			    if (this.mainwindow != null) this.mainwindow.dispose();
			    System.exit(0);
			    break;
		}
	}
	
	private void loadInfoTable(ETypeFile eTypeFile) {

		this.clearTable();

		if (this.mainwindow.getPanelMiddleMainWindow().isShowingGames()) {
			this.mainwindow.getHandlingPersistence().setListRooms(new ArrayList<>());
			this.mainwindow.getHandlingPersistence().loadFile(eTypeFile);

			this.mainwindow.getHandlingPersistence().getListRooms().forEach(room -> {
				Object[] row = {
					room.getRoomNumber(),
					room.getTypeOfRoom(),
					room.getEstado(),
					room.getEmployeeName()
				};
				this.mainwindow.getPanelMiddleMainWindow().addRow(row);
			});
			
		} else {
			this.mainwindow.getHandlingPersistence().setListReservations(new ArrayList<>());
			this.mainwindow.getHandlingPersistence().loadFile(eTypeFile);

			this.mainwindow.getHandlingPersistence().getListReservations().forEach(reservation -> {
				Object[] row = {
						reservation.getReservationCode(),
						reservation.getEntryDate(),
						reservation.getDeparture(),
						reservation.getCustomerName(),
						reservation.getNumberRoom(),
						reservation.isDeleted()
				};
				this.mainwindow.getPanelMiddleMainWindow().addRow(row);
			});
		}
	}
	
	private void clearTable(){
		for(int i = (this.mainwindow.getPanelMiddleMainWindow().getDtm().getRowCount() - 1) ; i >= 0 ; i--){	
			this.mainwindow.getPanelMiddleMainWindow().getDtm().removeRow(i);
		}	
	}
}
