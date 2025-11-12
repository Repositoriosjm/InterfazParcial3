package com.edu.uptc.Gui;

import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class PanelBottomMainWindow extends JPanel{
	private static final long serialVersionUID = 1L;
	private JButton btnExitTable;
	
	public PanelBottomMainWindow(MainWindow mainWindow) {
		setLayout(new FlowLayout());
		setBorder(new EmptyBorder(0, 0, 20, 0));
		setBackground(Color.WHITE);
		
		this.btnExitTable = new JButton("EXIT");
		this.btnExitTable.setIcon(new ImageIcon("resources/img/icons/exit.png"));
        this.btnExitTable.setActionCommand(HandlingEventsMainWindow.EXIT);
        this.btnExitTable.addActionListener(mainWindow.getHandlingEventsMainWindow());
		

		this.add(btnExitTable);
	}

	public JButton getBtnClearTable() {
		return btnExitTable;
	}

	public void setBtnClearTable(JButton btnClearTable) {
		this.btnExitTable = btnClearTable;
	}
}
