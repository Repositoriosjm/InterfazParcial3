package com.edu.uptc.Gui;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleAddRoom extends JPanel {
	private JLabel lblIdroomNumber;
	private JLabel lbltypeRoom;

	private StyledTextField inputroomNumber;
	private StyledTextField inputtypeRoom;
	
	public PanelMiddleAddRoom() {

this.setBackground(Color.WHITE);
		

		this.setBorder(new EmptyBorder(10, 35, 10, 35));
		
		setLayout(new GridLayout(14, 1));
		
		this.lblIdroomNumber = new JLabel("number of room");
		this.lbltypeRoom = new JLabel("digit the number of type room 1:Simpleroom 2:Doubleroom 3:Suiteroom");
		
		this.inputroomNumber= new StyledTextField(Boolean.FALSE);
		this.inputtypeRoom = new StyledTextField(Boolean.FALSE);
		
		this.add(this.lblIdroomNumber);
		this.add(this.inputroomNumber);
		this.add(this.lbltypeRoom);
		this.add(this.inputtypeRoom);
	}

	public JLabel getLblIdroomNumber() {
		return lblIdroomNumber;
	}

	public void setLblIdroomNumber(JLabel lblIdroomNumber) {
		this.lblIdroomNumber = lblIdroomNumber;
	}

	public JLabel getLbltypeRoom() {
		return lbltypeRoom;
	}

	public void setLbltypeRoom(JLabel lbltypeRoom) {
		this.lbltypeRoom = lbltypeRoom;
	}


	public StyledTextField getInputroomNumber() {
		return inputroomNumber;
	}

	public void setInputroomNumber(StyledTextField inputroomNumber) {
		this.inputroomNumber = inputroomNumber;
	}

	public StyledTextField getInputtypeRoom() {
		return inputtypeRoom;
	}

	public void setInputtypeRoom(StyledTextField inputtypeRoom) {
		this.inputtypeRoom = inputtypeRoom;
	}

	
	

}
