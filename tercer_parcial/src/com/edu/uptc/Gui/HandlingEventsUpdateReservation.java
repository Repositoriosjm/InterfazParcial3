package com.edu.uptc.Gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;

import javax.swing.JOptionPane;


import com.edu.uptc.persistence.*;

public class HandlingEventsUpdateReservation  implements ActionListener{

	private MainWindow mainWindow;
	public static final String GET_BACK = "GET_BACK";
	public static final String UPDATE_RESERVATION = "UPDATE_RESERVATION";
	HandlingPersistence hand;
	HandlingEventsMainWindow he;
	
	
	public HandlingEventsUpdateReservation(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
		this.hand = mainWindow.getHandlingPersistence();
		he = new HandlingEventsMainWindow(mainWindow);

	}
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case GET_BACK:
			this.mainWindow.getUpdateReservation().getPanelMiddleUpdateReservation().getInpureservationCode().setText("");
			this.mainWindow.getUpdateReservation().getPanelMiddleUpdateReservation().getInputDepartureDate().setText("");
			this.mainWindow.getUpdateReservation().setVisible(false);
			break;
		case UPDATE_RESERVATION:
			String code = this.mainWindow.getUpdateReservation().getPanelMiddleUpdateReservation().getInpureservationCode().getText();
			String date = this.mainWindow.getUpdateReservation().getPanelMiddleUpdateReservation().getInputDepartureDate().getText();
			
			if(code.isEmpty() || date.isEmpty()) {
				JOptionPane.showMessageDialog(null,"anyone input can be empty", "error", JOptionPane.INFORMATION_MESSAGE);
			}
			
			
			boolean exist = hand.existReservation(code);
			if(!exist) {
			    JOptionPane.showMessageDialog(null, "the reservation dont exist try again", "error", JOptionPane.ERROR_MESSAGE);
			    break;
				
			}
			
			
			LocalDateTime datedeparture = hand.parseAndValidateDate(date);
			if (datedeparture == null) {
			    JOptionPane.showMessageDialog(null, "date invalid. try again.", "error", JOptionPane.ERROR_MESSAGE);
			    break;
			}
			
			String update = hand.updateReservation(code, datedeparture);
			
			if(update.equals("reseravation dont find try again")) {
				JOptionPane.showMessageDialog(null, "reseravation dont find try again", "error", JOptionPane.ERROR_MESSAGE);
			    break;
			}else if (update.equals("reservation dont find try again")) {
			    JOptionPane.showMessageDialog(null, "reservation dont find try again.", "error", JOptionPane.ERROR_MESSAGE);
			    break;
				
			}else if(update.equals("alright exist a date of departure")) {
			    JOptionPane.showMessageDialog(null, "alright exist a date of departure for this reservation.", "error", JOptionPane.ERROR_MESSAGE);
			    break;
				
			}else if(update.equals("departure cant be before entrydate try again")) {
			    JOptionPane.showMessageDialog(null, "departure cant be before entrydate try again.", "error", JOptionPane.ERROR_MESSAGE);
			    break;
				
			}else {
			    JOptionPane.showMessageDialog(null, "updated sucessfully.", "Entrada inválida", JOptionPane.INFORMATION_MESSAGE);
				this.mainWindow.getUpdateReservation().getPanelMiddleUpdateReservation().getInpureservationCode().setText("");
				this.mainWindow.getUpdateReservation().getPanelMiddleUpdateReservation().getInputDepartureDate().setText("");
			    this.mainWindow.getUpdateReservation().setVisible(false);
			    
			    he.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, HandlingEventsMainWindow.SEE_RESERVATIONS));
			    
			    break;
				
			}
		}
		
	}
	
	

}
