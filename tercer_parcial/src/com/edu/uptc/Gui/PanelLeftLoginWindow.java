package com.edu.uptc.Gui;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class PanelLeftLoginWindow extends JPanel {
    private static final long serialVersionUID = 1L;
    private Image backgroundImage;

    public PanelLeftLoginWindow() {
        setPreferredSize(new Dimension(300, getHeight()));

        try {
            backgroundImage = new ImageIcon(
                getClass().getResource("u.png")
            ).getImage();
        } catch (Exception e) {
            System.err.println("No se pudo cargar la imagen: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
