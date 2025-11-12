package com.edu.uptc.Gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import com.edu.uptc.persistence.HandlingPersistence;

public class HandlingEventsDeleteReservation implements ActionListener{

private MainWindow mainWindow;
	public static final String GET_BACK = "GET_BACK";
	public static final String DELETE_RESERVATION = "DELETE_RESERVATION";
	HandlingPersistence hand;
	HandlingEventsMainWindow he;
	
	public HandlingEventsDeleteReservation(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
		this.hand = mainWindow.getHandlingPersistence();

		he = new HandlingEventsMainWindow(mainWindow);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case GET_BACK:
			this.mainWindow.getDeleteReservation().getPanelMiddleDeleteReservation().getInputCodeReservation().setText("");
			this.mainWindow.getDeleteReservation().setVisible(false);
			break;
		case DELETE_RESERVATION:
			String del = this.mainWindow.getDeleteReservation().getPanelMiddleDeleteReservation().getInputCodeReservation().getText();
			
			if(del.isEmpty()) {
				JOptionPane.showMessageDialog(null,"the input cant be  emtpy try again");
				break;
			}
			
			String delete = hand.deleteReservation(del);
			
			if(delete.equals("deleted succesfully")) {
				JOptionPane.showMessageDialog(null, "deleted succesfully", "invalid", JOptionPane.INFORMATION_MESSAGE);
				this.mainWindow.getDeleteReservation().getPanelMiddleDeleteReservation().getInputCodeReservation().setText("");
				this.mainWindow.getDeleteReservation().setVisible(false);
			    he.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, HandlingEventsMainWindow.SEE_RESERVATIONS));
			}else if(delete.equals("the reservation already have been deleted before")) {
				JOptionPane.showMessageDialog(null,"the reservation already have been deleted before","erro",JOptionPane.INFORMATION_MESSAGE);
			}else {
				JOptionPane.showMessageDialog(null, "reservation dont finded try again","error", JOptionPane.INFORMATION_MESSAGE);
			}
			
			
			break;
			
		}
	}

}
