package com.edu.uptc.Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;


public class AddReservation extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelMiddleAddReservation panelMiddleAddReservation;
	private PanelSouthAddReservation panelSouthAddReservation;
	
	public AddReservation(MainWindow mainWindow) {
		setSize(600, 750);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		this.panelMiddleAddReservation = new PanelMiddleAddReservation();
		this.panelSouthAddReservation = new PanelSouthAddReservation(mainWindow);
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("Add reservation");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
		
		panelNorth.add(this.lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelNorth, BorderLayout.NORTH);
		this.add(this.panelMiddleAddReservation, BorderLayout.CENTER);
		this.add(panelSouthAddReservation, BorderLayout.SOUTH);

	}

	public JLabel getLblTitle() {
		return lblTitle;
	}

	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}

	public PanelMiddleAddReservation getPanelMiddleAddReservation() {
		return panelMiddleAddReservation;
	}

	public void setPanelMiddleAddReservation(PanelMiddleAddReservation panelMiddleAddReservation) {
		this.panelMiddleAddReservation = panelMiddleAddReservation;
	}

	public PanelSouthAddReservation getPanelSouthAddReservation() {
		return panelSouthAddReservation;
	}

	public void setPanelSouthAddReservation(PanelSouthAddReservation panelSouthAddReservation) {
		this.panelSouthAddReservation = panelSouthAddReservation;
	}
	
	
}
	
	
