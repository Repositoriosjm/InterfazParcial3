package com.edu.uptc.Gui;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;


public class PanelMiddleMainWindow extends JPanel {
	private static final long serialVersionUID = 1L;
	
	private DefaultTableModel dtm;
	private JTable table;
	private MainWindow mainWindow;
	private boolean showingRooms = true; 
	
	public PanelMiddleMainWindow(MainWindow mainWindow) {
		setLayout(new GridLayout(1, 1));
		setBorder(new EmptyBorder(40, 10, 10, 10));
		setBackground(Color.WHITE);
		this.mainWindow = mainWindow;
		this.buildComponents();
		this.addComponents();
		this.addKeyListenerToSwitchTables(); 
	}
	
	private void buildComponents() {
		String[] titles = {"room Number" , "type Room" , "state", "employee Name"};
		dtm = new DefaultTableModel(titles, 0);
		table = new JTable(dtm);
		table.setBackground(Color.WHITE);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		this.table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
		    @Override
		    public void valueChanged(ListSelectionEvent e) {
		        if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
		            int fila = table.getSelectedRow();
		            String code = table.getValueAt(fila, 0).toString();

		        }
		    }
		});

	}
	
	public void setDefaultTableModel(String[] titles) {
		dtm = new DefaultTableModel(titles, 0);
		this.table.setModel(dtm);
	}
	
	private void addComponents() {
		this.add(new JScrollPane(table));	
	}
	
	public void addRow(Object[] row) {
		dtm.addRow(row);
	}

	public DefaultTableModel getDtm() {
		return dtm;
	}

	public void setDtm(DefaultTableModel dtm) {
		this.dtm = dtm;
	}

	public JTable getTable() {
		return table;
	}
	
	public void setTable(JTable table) {
		this.table = table;
	}


	private void addKeyListenerToSwitchTables() {
		table.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_G) {
					showRoomTable();
				}
				if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_S) {
					showReservationsTable();
				}
			}
		});
	}

	public void showRoomTable() {
		String[] titles = {"room Number" , "type Room" , "state", "employee Name"};
		setDefaultTableModel(titles);
		showingRooms = true;
		System.out.println("Vista: tabla de Rooms");
	}

	public void showReservationsTable() {
		String[] titles = {"reservation Code", "entry Date", "departure", "customer Name", "number room", "deleted"};
		setDefaultTableModel(titles);
		showingRooms = false;
		System.out.println("Vista: tabla de reservaciones");
	}

	public boolean isShowingGames() {
		return showingRooms;
	}
}
