package com.edu.uptc.Gui;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class UpdateReservation extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelMiddleUpdateReservation panelMiddleUpdateReservation;
	private PanelSouthUpdateReservation panelSouthUpdateReservation;
	
	public UpdateReservation(MainWindow mainWindow) {
		setSize(600, 750);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		this.panelMiddleUpdateReservation = new PanelMiddleUpdateReservation();
		this.panelSouthUpdateReservation = new PanelSouthUpdateReservation(mainWindow);
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("Update Reservation");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
		
		panelNorth.add(this.lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelNorth, BorderLayout.NORTH);
		this.add(this.panelMiddleUpdateReservation, BorderLayout.CENTER);
		this.add(panelSouthUpdateReservation, BorderLayout.SOUTH);
		
	}

	public JLabel getLblTitle() {
		return lblTitle;
	}

	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}

	public PanelMiddleUpdateReservation getPanelMiddleUpdateReservation() {
		return panelMiddleUpdateReservation;
	}

	public void setPanelMiddleUpdateReservation(PanelMiddleUpdateReservation panelMiddleUpdateReservation) {
		this.panelMiddleUpdateReservation = panelMiddleUpdateReservation;
	}

	public PanelSouthUpdateReservation getPanelSouthUpdateReservation() {
		return panelSouthUpdateReservation;
	}

	public void setPanelSouthUpdateReservation(PanelSouthUpdateReservation panelSouthUpdateReservation) {
		this.panelSouthUpdateReservation = panelSouthUpdateReservation;
	}
	
	

}
