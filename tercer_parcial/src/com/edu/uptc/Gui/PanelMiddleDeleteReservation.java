package com.edu.uptc.Gui;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
public class PanelMiddleDeleteReservation extends JPanel {
	private JLabel lblCodeReservation;

	private StyledTextField inputCodeReservation;
	
	public PanelMiddleDeleteReservation() {

		this.setBackground(Color.WHITE);
				

				this.setBorder(new EmptyBorder(10, 35, 10, 35));
				
				setLayout(new GridLayout(14, 1));
				
				this.lblCodeReservation = new JLabel("id of reservation");
				
				this.inputCodeReservation= new StyledTextField(Boolean.FALSE);
				
				this.add(this.lblCodeReservation);
				this.add(this.inputCodeReservation);
			}

	public JLabel getLblCodeReservation() {
		return lblCodeReservation;
	}

	public void setLblCodeReservation(JLabel lblCodeReservation) {
		this.lblCodeReservation = lblCodeReservation;
	}

	public StyledTextField getInputCodeReservation() {
		return inputCodeReservation;
	}

	public void setInputCodeReservation(StyledTextField inputCodeReservation) {
		this.inputCodeReservation = inputCodeReservation;
	}

	
}
