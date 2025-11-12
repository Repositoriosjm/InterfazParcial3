package com.edu.uptc.Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import com.edu.uptc.persistence.*;

public class MainWindow extends JFrame {
    private static final long serialVersionUID = 1L;

    private OptionsBar optionBar;
    private PanelBottomMainWindow panelBottomMainWindow;
    private PanelMiddleMainWindow panelMiddleMainWindow;
    
    
    
    private AddReservation addReservation;
    private UpdateReservation updateReservation;
    private AddRoom addRoom;
    private DeleteReservation deleteReservation;
 
    private HandlingEventsMainWindow handlingEventsMainWindow;
    private HandlingPersistence handlingPersistence;

    public MainWindow() {
        setSize(1024, 690);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBackground(Color.WHITE);
        
        this.handlingEventsMainWindow = new HandlingEventsMainWindow(this);

        
        this.panelBottomMainWindow = new PanelBottomMainWindow(this);
        this.panelMiddleMainWindow = new PanelMiddleMainWindow(this);

        this.handlingPersistence = new HandlingPersistence();


        this.optionBar = new OptionsBar(this);
        
        this.setJMenuBar(optionBar);
        this.add(panelBottomMainWindow, BorderLayout.SOUTH);
        this.add(this.panelMiddleMainWindow, BorderLayout.CENTER);
        
        this.addRoom = new AddRoom(this);
        this.deleteReservation = new DeleteReservation(this);
        this.updateReservation = new UpdateReservation(this);
        this.addReservation = new AddReservation(this);
        
    }

	public AddReservation getAddReservation() {
		return addReservation;
	}

	public void setAddReservation(AddReservation addReservation) {
		this.addReservation = addReservation;
	}

	public UpdateReservation getUpdateReservation() {
		return updateReservation;
	}

	public void setUpdateReservation(UpdateReservation updateReservation) {
		this.updateReservation = updateReservation;
	}

	public AddRoom getAddRoom() {
		return addRoom;
	}

	public void setAddRoom(AddRoom addRoom) {
		this.addRoom = addRoom;
	}

	public DeleteReservation getDeleteReservation() {
		return deleteReservation;
	}

	public void setDeleteReservation(DeleteReservation deleteReservation) {
		this.deleteReservation = deleteReservation;
	}

	public HandlingEventsMainWindow getHandlingEventsMainWindow() {
		return handlingEventsMainWindow;
	}

	public void setHandlingEventsMainWindow(HandlingEventsMainWindow handlingEventsMainWindow) {
		this.handlingEventsMainWindow = handlingEventsMainWindow;
	}

	public HandlingPersistence getHandlingPersistence() {
		return handlingPersistence;
	}

	public void setHandlingPersistence(HandlingPersistence handlingPersistence) {
		this.handlingPersistence = handlingPersistence;
	}
	
	
    
	public PanelMiddleMainWindow getPanelMiddleMainWindow() {
		return panelMiddleMainWindow;
	}

	public void setPanelMiddleMainWindow(PanelMiddleMainWindow panelMiddleMainWindow) {
		this.panelMiddleMainWindow = panelMiddleMainWindow;
	}
    
}