package com.edu.uptc.Gui;

import java.awt.Color;
import javax.swing.*;
import javax.swing.ImageIcon;

public class OptionsBar extends JMenuBar {
    private static final long serialVersionUID = 1L;

   
    private JMenu optObj1;
    private JMenu optObj2;


    private JMenuItem optCreateRoom;
    private JMenuItem optSeeRooms;

    private JMenuItem addReservation;
    private JMenuItem seeReservation;
    private JMenuItem deleteReservation;
    private JMenuItem updateReservation;


 

    private MainWindow mainWindow;

    public OptionsBar(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.setBackground(Color.WHITE);

        this.optObj1 = new JMenu("Rooms Hotel Options");
        this.optObj1.setIcon(new ImageIcon("resources/img/icons/room.png"));

        this.optObj2 = new JMenu("Reservations Options");
        this.optObj2.setIcon(new ImageIcon("resources/img/icons/reserva.png"));


        
        
        this.optCreateRoom = new JMenuItem("Add Room");
        this.optCreateRoom.setIcon(new ImageIcon("resources/img/icons/addR.png"));
        this.optCreateRoom.setActionCommand(HandlingEventsMainWindow.CREATE_ROOM);
        this.optCreateRoom.addActionListener(mainWindow.getHandlingEventsMainWindow());

        this.optSeeRooms = new JMenuItem("See Rooms");
        this.optSeeRooms.setIcon(new ImageIcon("resources/img/icons/see.png"));
        this.optSeeRooms.setActionCommand(HandlingEventsMainWindow.SEE_ROOMS);
        this.optSeeRooms.addActionListener(mainWindow.getHandlingEventsMainWindow());


        
        
        
        this.addReservation = new JMenuItem("Add Reservation");
        this.addReservation.setIcon(new ImageIcon("resources/img/icons/libro.png"));
        this.addReservation.setActionCommand(HandlingEventsMainWindow.CREATE_RESERVATION);
        this.addReservation.addActionListener(mainWindow.getHandlingEventsMainWindow());

        this.seeReservation = new JMenuItem("See Reservations");
        this.seeReservation.setIcon(new ImageIcon("resources/img/icons/see2.png"));
        this.seeReservation.setActionCommand(HandlingEventsMainWindow.SEE_RESERVATIONS);
        this.seeReservation.addActionListener(mainWindow.getHandlingEventsMainWindow());

        this.deleteReservation = new JMenuItem("Delete Reservation");
        this.deleteReservation.setIcon(new ImageIcon("resources/img/icons/delete2.png"));
        this.deleteReservation.setActionCommand(HandlingEventsMainWindow.DELETE_RESERVATION);
        this.deleteReservation.addActionListener(mainWindow.getHandlingEventsMainWindow());
        
        this.updateReservation = new JMenuItem("Update Reservation");
        this.updateReservation.setIcon(new ImageIcon("resources/img/icons/sort.png"));
        this.updateReservation.setActionCommand(HandlingEventsMainWindow.UPDATE_RESERVATION);
        this.updateReservation.addActionListener(mainWindow.getHandlingEventsMainWindow());

        
        

        this.optObj1.add(this.optCreateRoom);
        this.optObj1.add(this.optSeeRooms);


        this.optObj2.add(this.addReservation);
        this.optObj2.add(this.seeReservation);
        this.optObj2.add(this.updateReservation);
        this.optObj2.add(this.deleteReservation);

    
        this.add(optObj1);
        this.add(optObj2);
    }
}
