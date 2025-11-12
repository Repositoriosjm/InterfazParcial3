package com.edu.uptc.Gui;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;



public class PanelSouthAddRoom extends JPanel{
	private static final long serialVersionUID = 1L;
	private JButton btnBack;
	private JButton btnAccept;
	

	private HandlingEventsAddRoom handlingEventsAddRoom;
	
	public PanelSouthAddRoom(MainWindow mainWindow) {
		setLayout(new FlowLayout());
				
				this.setBorder(new EmptyBorder(0, 0, 50, 0));
				
				this.setBackground(Color.WHITE);

				handlingEventsAddRoom = new HandlingEventsAddRoom(mainWindow);
				
				this.btnBack = new JButton("return");
				this.btnBack.setIcon(new ImageIcon("resources/img/icons/back.png"));
				this.btnBack.setActionCommand(HandlingEventsAddRoom.GET_BACK);
				this.btnBack.addActionListener(handlingEventsAddRoom);
				
				this.btnAccept = new JButton("Accept");
				this.btnAccept.setIcon(new ImageIcon("resources/img/icons/ok.png"));
				this.btnAccept.setActionCommand(HandlingEventsAddRoom.ADD_ROOM);
				this.btnAccept.addActionListener(handlingEventsAddRoom);
				
				

				this.add(btnBack);
				this.add(btnAccept);
			}

}
