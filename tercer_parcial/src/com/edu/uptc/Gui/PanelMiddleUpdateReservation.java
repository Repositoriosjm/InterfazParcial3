package com.edu.uptc.Gui;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleUpdateReservation extends JPanel{
	
	private JLabel lblreservationCode;
	private JLabel lblDepartureDate;
	
	private StyledTextField inpureservationCode;
	private StyledTextField inputDepartureDate;
	
	
	public PanelMiddleUpdateReservation() {
	
	this.setBackground(Color.WHITE);
	this.setBorder(new EmptyBorder(10, 35, 10, 35));
	
	setLayout(new GridLayout(14, 1));
	
	this.inpureservationCode= new StyledTextField(Boolean.FALSE);
	this.inputDepartureDate = new StyledTextField(Boolean.FALSE);
	
	this.lblreservationCode = new JLabel("id");
	this.lblDepartureDate = new JLabel("digit the departure-date with the format yyyy,MM,dd,HH,mm,ss");
	
	
	this.add(this.lblreservationCode);
	this.add(this.inpureservationCode);
	this.add(this.lblDepartureDate);
	this.add(this.inputDepartureDate);
   }


	public JLabel getLblreservationCode() {
		return lblreservationCode;
	}


	public void setLblreservationCode(JLabel lblreservationCode) {
		this.lblreservationCode = lblreservationCode;
	}


	public JLabel getLblDepartureDate() {
		return lblDepartureDate;
	}


	public void setLblDepartureDate(JLabel lblDepartureDate) {
		this.lblDepartureDate = lblDepartureDate;
	}


	public StyledTextField getInpureservationCode() {
		return inpureservationCode;
	}


	public void setInpureservationCode(StyledTextField inpureservationCode) {
		this.inpureservationCode = inpureservationCode;
	}


	public StyledTextField getInputDepartureDate() {
		return inputDepartureDate;
	}


	public void setInputDepartureDate(StyledTextField inputDepartureDate) {
		this.inputDepartureDate = inputDepartureDate;
	}
	
	
	
	

}
