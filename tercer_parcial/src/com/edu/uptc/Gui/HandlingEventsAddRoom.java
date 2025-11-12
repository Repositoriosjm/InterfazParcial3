package com.edu.uptc.Gui;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;


public class HandlingEventsAddRoom implements ActionListener{
	
private MainWindow mainWindow;
	
	public static final String GET_BACK = "GET_BACK";
	public static final String ADD_ROOM = "ADD_ROOM";
	HandlingEventsMainWindow he;
	
	public HandlingEventsAddRoom(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
		he = new HandlingEventsMainWindow(mainWindow);
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		switch(e.getActionCommand()) {
		case GET_BACK:
			this.mainWindow.getAddRoom().getPanelMiddleAddRoom().getInputroomNumber().setText("");
			this.mainWindow.getAddRoom().getPanelMiddleAddRoom().getInputtypeRoom().setText("");
			this.mainWindow.getAddRoom().setVisible(false);
			break;
		case ADD_ROOM:
			String id = this.mainWindow.getAddRoom().getPanelMiddleAddRoom().getInputroomNumber().getText();
			String typeRoom = this.mainWindow.getAddRoom().getPanelMiddleAddRoom().getInputtypeRoom().getText();
	
			
			if(id.isEmpty()) {
				JOptionPane.showMessageDialog(null, "the id cant be empty", "error", JOptionPane.ERROR_MESSAGE);
			}
			
			if(typeRoom.isEmpty()) {
				JOptionPane.showMessageDialog(null,"the type-room cant be empty", "error",JOptionPane.ERROR_MESSAGE);
			}
			int idparsed;
			int typeparsed;
			try {
			    idparsed = Integer.parseInt(id);
			    typeparsed = Integer.parseInt(typeRoom);
			} catch (NumberFormatException i) {
			    JOptionPane.showMessageDialog(null, "the number-room and type-room should be enter numbers", "Error", JOptionPane.ERROR_MESSAGE);
			    return; 
			}
			
			String addRoom = this.mainWindow.getHandlingPersistence().addHabitacion(idparsed, typeparsed);
			if(addRoom.equals("room created succesfully")) {
				



				this.mainWindow.getAddRoom().getPanelMiddleAddRoom().getInputroomNumber().setText("");
				this.mainWindow.getAddRoom().getPanelMiddleAddRoom().getInputtypeRoom().setText("");
				this.mainWindow.getAddRoom().setVisible(false);
				
				JOptionPane.showMessageDialog(null, "room created succesfully");

			    he.actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, HandlingEventsMainWindow.SEE_ROOMS));
			}else {


				JOptionPane.showMessageDialog(null, addRoom, "Error", JOptionPane.ERROR_MESSAGE);
			}

			
			break;
		}
		
	}
	
	

}
