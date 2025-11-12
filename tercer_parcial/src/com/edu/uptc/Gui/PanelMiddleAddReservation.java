package com.edu.uptc.Gui;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelMiddleAddReservation extends JPanel{
	private JLabel lblreservationCode;
	private JLabel lblentryDate;
	private JLabel lblcustomerName;
	private JLabel lblnumberRoom;
	

	private StyledTextField inpureservationCode;
	private StyledTextField inputentryDate;
	private StyledTextField inputcustomerName;
	private StyledTextField inputnumberRoom;
	
	public PanelMiddleAddReservation() {

		this.setBackground(Color.WHITE);
				

				this.setBorder(new EmptyBorder(10, 35, 10, 35));
				
				setLayout(new GridLayout(14, 1));
				
				this.lblreservationCode = new JLabel("id");
				this.lblentryDate = new JLabel("digit the entry-date with the format yyyy,MM,dd,HH,mm,ss");
				this.lblcustomerName = new JLabel("customer name");
				this.lblnumberRoom = new JLabel("number room");
				
				this.inpureservationCode= new StyledTextField(Boolean.FALSE);
				this.inputentryDate = new StyledTextField(Boolean.FALSE);
				this.inputcustomerName = new StyledTextField(Boolean.FALSE);
				this.inputnumberRoom= new StyledTextField(Boolean.FALSE);
				
				this.add(this.lblreservationCode);
				this.add(this.inpureservationCode);
				this.add(this.lblentryDate);
				this.add(this.inputentryDate);
				this.add(this.lblcustomerName);
				this.add(this.inputcustomerName);
				this.add(this.lblnumberRoom);
				this.add(this.inputnumberRoom);
			}

	public JLabel getLblreservationCode() {
		return lblreservationCode;
	}

	public void setLblreservationCode(JLabel lblreservationCode) {
		this.lblreservationCode = lblreservationCode;
	}

	public JLabel getLblentryDate() {
		return lblentryDate;
	}

	public void setLblentryDate(JLabel lblentryDate) {
		this.lblentryDate = lblentryDate;
	}


	public JLabel getLblcustomerName() {
		return lblcustomerName;
	}

	public void setLblcustomerName(JLabel lblcustomerName) {
		this.lblcustomerName = lblcustomerName;
	}

	public JLabel getLblnumberRoom() {
		return lblnumberRoom;
	}

	public void setLblnumberRoom(JLabel lblnumberRoom) {
		this.lblnumberRoom = lblnumberRoom;
	}

	public StyledTextField getInpureservationCode() {
		return inpureservationCode;
	}

	public void setInpureservationCode(StyledTextField inpureservationCode) {
		this.inpureservationCode = inpureservationCode;
	}

	public StyledTextField getInputentryDate() {
		return inputentryDate;
	}

	public void setInputentryDate(StyledTextField inputentryDate) {
		this.inputentryDate = inputentryDate;
	}


	public StyledTextField getInputcustomerName() {
		return inputcustomerName;
	}

	public void setInputcustomerName(StyledTextField inputcustomerName) {
		this.inputcustomerName = inputcustomerName;
	}

	public StyledTextField getInputnumberRoom() {
		return inputnumberRoom;
	}

	public void setInputnumberRoom(StyledTextField inputnumberRoom) {
		this.inputnumberRoom = inputnumberRoom;
	}
	

}


