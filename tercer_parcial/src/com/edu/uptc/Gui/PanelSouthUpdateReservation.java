package com.edu.uptc.Gui;


import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelSouthUpdateReservation extends JPanel {
	
	private static final long serialVersionUID = 1L;
	private JButton btnBack;
	private JButton btnAccept;
	

	private HandlingEventsUpdateReservation handlingEventsAddReservation;
	
	public PanelSouthUpdateReservation(MainWindow mainWindow) {
		setLayout(new FlowLayout());
				
				this.setBorder(new EmptyBorder(0, 0, 50, 0));
				
				this.setBackground(Color.WHITE);

				handlingEventsAddReservation = new HandlingEventsUpdateReservation(mainWindow);
				
				this.btnBack = new JButton("return");
				this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
				this.btnBack.setActionCommand(HandlingEventsUpdateReservation.GET_BACK);
				this.btnBack.addActionListener(handlingEventsAddReservation);
				
				this.btnAccept = new JButton("Accept");
				this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
				this.btnAccept.setActionCommand(HandlingEventsUpdateReservation.UPDATE_RESERVATION);
				this.btnAccept.addActionListener(handlingEventsAddReservation);
				
				

				this.add(btnBack);
				this.add(btnAccept);
			}

}
