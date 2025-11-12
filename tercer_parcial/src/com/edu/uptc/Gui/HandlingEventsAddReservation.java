package com.edu.uptc.Gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;

import javax.swing.JOptionPane;

import com.edu.uptc.persistence.*;


public class HandlingEventsAddReservation implements ActionListener{


private MainWindow mainWindow;
	public static final String GET_BACK = "GET_BACK";
	public static final String ADD_RESERVATION = "ADD_RESERVATION";
	HandlingPersistence hand;

	HandlingEventsMainWindow he;
	public HandlingEventsAddReservation(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
		this.hand = mainWindow.getHandlingPersistence();

		he = new HandlingEventsMainWindow(mainWindow);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case GET_BACK:
			this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInpureservationCode().setText("");
			this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputentryDate().setText("");
			this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputcustomerName().setText("");
			this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputnumberRoom().setText("");
			this.mainWindow.getAddReservation().setVisible(false);
			break;
		case ADD_RESERVATION:
			String id = this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInpureservationCode().getText();
			String  entry = this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputentryDate().getText();
			String customer = this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputcustomerName().getText();
			String roomnumber = this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputnumberRoom().getText();
			
			if(id.isEmpty() || entry.isEmpty() || customer.isEmpty() || roomnumber.isEmpty()) {
				JOptionPane.showMessageDialog(null, "anyone input cant be empty", "error",JOptionPane.ERROR_MESSAGE);
			}
			
			int numberRoom = 0;
			String code="";
			
			try {
				numberRoom = Integer.parseInt(roomnumber);
				
			}catch(NumberFormatException n){
			    JOptionPane.showMessageDialog(null, "the room-number should be a int number try again", "error", JOptionPane.ERROR_MESSAGE);
				break;
			}
			
			String find = hand.ExistReservation(id);
			if(find.equals("alright exist an reservation with that code try again")) {
				JOptionPane.showMessageDialog(null,"alright exist an reservation with that code try again","error",JOptionPane.INFORMATION_MESSAGE);
				break;
			}
			
			boolean verifi = hand.verifyDisponibility(numberRoom);
			if(verifi==false) {
			    JOptionPane.showMessageDialog(null, "the room dont exist or maybe isnt available try again", "error", JOptionPane.ERROR_MESSAGE);
				break;
			}
			code = id;
			
			LocalDateTime dateEntry = hand.parseAndValidateDate(entry);
			if (dateEntry == null) {
			    JOptionPane.showMessageDialog(null, "date invalid. try again.", "error", JOptionPane.ERROR_MESSAGE);
			    break;
			}
			
			
			boolean addR = hand.addReservation(code, dateEntry,  customer, numberRoom);
			if(addR) {
				this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInpureservationCode().setText("");
				this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputentryDate().setText("");
				this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputcustomerName().setText("");
				this.mainWindow.getAddReservation().getPanelMiddleAddReservation().getInputnumberRoom().setText("");
				this.mainWindow.getAddReservation().setVisible(false);
			    JOptionPane.showMessageDialog(null, "reservation created succesfully.", "Entrada válida", JOptionPane.INFORMATION_MESSAGE);

			    he.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, HandlingEventsMainWindow.SEE_RESERVATIONS));
			}else {
			    JOptionPane.showMessageDialog(null, "cant be created the reservation.", "Entrada inválida", JOptionPane.ERROR_MESSAGE);
			}
			
			break;
		}
		
	}

	
	
}
