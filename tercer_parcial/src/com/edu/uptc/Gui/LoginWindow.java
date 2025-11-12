package com.edu.uptc.Gui;

import java.awt.BorderLayout;

import javax.swing.JFrame;

	
public class LoginWindow extends JFrame{
	private static final long serialVersionUID = 1L;
	private PanelLeftLoginWindow panelLeftLoginWindow;
	private PanelRightLoginWindow panelRightLoginWindow;
	
		public LoginWindow() {
			this.initComponents();
			this.addComponents();
		}
		
		private void initComponents() {
			setUpScreen();
			initializeComponent();
		}

		private void setUpScreen() {
		
			setSize(800, 400);
			setLocationRelativeTo(null);
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			setLayout(new BorderLayout());
			setResizable(false);
		}
		
		private void initializeComponent() {
			this.panelLeftLoginWindow = new PanelLeftLoginWindow();
			this.panelRightLoginWindow = new PanelRightLoginWindow();
		}
		
		private void addComponents() {
			this.add(panelLeftLoginWindow, BorderLayout.WEST);
			this.add(panelRightLoginWindow, BorderLayout.EAST);
		}
		
		public PanelLeftLoginWindow getPanelLeftLoginWindow() {
			return panelLeftLoginWindow;
		}
		public void setPanelLeftLoginWindow(PanelLeftLoginWindow panelLeftLoginWindow) {
			this.panelLeftLoginWindow = panelLeftLoginWindow;
		}
		public PanelRightLoginWindow getPanelRightLoginWindow() {
			return panelRightLoginWindow;
		}
		public void setPanelRightLoginWindow(PanelRightLoginWindow panelRightLoginWindow) {
			this.panelRightLoginWindow = panelRightLoginWindow;
		}
		

	}

	
	
	

