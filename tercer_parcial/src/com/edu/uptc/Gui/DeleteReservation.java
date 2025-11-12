package com.edu.uptc.Gui;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class DeleteReservation extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lblTitle;
	private PanelMiddleDeleteReservation panelMiddleDeleteReservation;
	private PanelSouthDeleteReservation panelSouthDeleteReservation;
	
	public DeleteReservation(MainWindow mainWindow) {
		setSize(600, 750);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setResizable(false);
		setLayout(new BorderLayout());
		this.panelMiddleDeleteReservation = new PanelMiddleDeleteReservation();
		this.panelSouthDeleteReservation = new PanelSouthDeleteReservation(mainWindow);
		
		JPanel panelNorth = new JPanel();
		
		this.lblTitle = new JLabel("delete reservation");
		Font fontAux = lblTitle.getFont();
		Font fontTitle = new Font(fontAux.getName(), Font.BOLD, 24);
		this.lblTitle.setFont(fontTitle);
		panelNorth.setBorder(new EmptyBorder(15, 0, 15, 0));
		
		panelNorth.add(this.lblTitle);
		panelNorth.setBackground(Color.WHITE);
		
		this.add(panelNorth, BorderLayout.NORTH);
		this.add(this.panelMiddleDeleteReservation, BorderLayout.CENTER);
		this.add(panelSouthDeleteReservation, BorderLayout.SOUTH);
		
	}

	public JLabel getLblTitle() {
		return lblTitle;
	}

	public void setLblTitle(JLabel lblTitle) {
		this.lblTitle = lblTitle;
	}

	public PanelMiddleDeleteReservation getPanelMiddleDeleteReservation() {
		return panelMiddleDeleteReservation;
	}

	public void setPanelMiddleDeleteReservation(PanelMiddleDeleteReservation panelMiddleDeleteReservation) {
		this.panelMiddleDeleteReservation = panelMiddleDeleteReservation;
	}

	public PanelSouthDeleteReservation getPanelSouthDeleteReservation() {
		return panelSouthDeleteReservation;
	}

	public void setPanelSouthDeleteReservation(PanelSouthDeleteReservation panelSouthDeleteReservation) {
		this.panelSouthDeleteReservation = panelSouthDeleteReservation;
	}

	
}
