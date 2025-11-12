package com.edu.uptc.Gui;

import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingUtilities;

import com.edu.uptc.enums.ETypeFile;
import com.edu.uptc.model.*;
import com.edu.uptc.persistence.*;

public class HandlingEventsLoginWindow implements ActionListener {

    public static final String VALIDATE_LOGIN = "VALIDATE_LOGIN";
    private PanelRightLoginWindow panelRightLoginWindow;
    private HandlingPersistence handlingPersistense;
    private MainWindow mainWindow;
    public String name;

    public HandlingEventsLoginWindow(PanelRightLoginWindow panelRightLoginWindow, MainWindow mainWindow) {
        this.panelRightLoginWindow = panelRightLoginWindow;
        this.mainWindow = mainWindow;
        this.handlingPersistense = new HandlingPersistence(); // ← IMPORTANTE
        this.handlingPersistense.loadFile(ETypeFile.PLAIN);
        this.mainWindow.setHandlingPersistence(this.handlingPersistense);
        this.name = "";
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch(e.getActionCommand()) {
            case VALIDATE_LOGIN:
                String nameuser = panelRightLoginWindow.getInputUserName().getText();
                String password = panelRightLoginWindow.getInputPassword().getText();
                
                if(Boolean.TRUE.equals(this.handlingPersistense.exist(nameuser, password))) {
                    Window ventana = SwingUtilities.getWindowAncestor(panelRightLoginWindow);
                    if (ventana != null) {
                    	name=nameuser;
                    	handlingPersistense.setNameEmployee(nameuser);
                        ventana.setVisible(false);
                        mainWindow.setVisible(true);
                        panelRightLoginWindow.getLblMessageError().setVisible(false);
                    }
                } else {
                    panelRightLoginWindow.getLblMessageError().setVisible(true);
                }
                break;
        }
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
    
}
