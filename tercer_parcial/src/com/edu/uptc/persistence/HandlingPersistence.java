package com.edu.uptc.persistence;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.stream.Collectors;


import com.edu.uptc.constants.CommonConstants;

import com.edu.uptc.model.*;
import com.edu.uptc.enums.ETypeFile;
import com.edu.uptc.enums.Estado;
import com.edu.uptc.enums.TypeRoom;
import com.edu.uptc.interfaces.IActionFile;


import java.io.File;
import java.time.DateTimeException;
import java.time.LocalDateTime;
public class HandlingPersistence extends FileManager implements IActionFile{

	private List<Employee> ListEmployees;
	private List<RoomHotel> ListRooms;
	private List<Reservation> ListReservations;
	private String nameEmployee;
	
	public HandlingPersistence(){
		this.ListEmployees=new ArrayList<>();
		this.ListRooms=new ArrayList<>();
		this.ListReservations=new ArrayList<>();
		
		this.nameEmployee="";
		
		String plainPath = config.getPathFiles().concat("persistence.txt");
        if (!new File(plainPath).exists()) {
            dumpFile(ETypeFile.PLAIN);
        }
        this.ListEmployees.clear();
        loadFile(ETypeFile.PLAIN);
        

        
        String jsonpath=config.getPathFiles().concat("persistence.json");
        if(!new File(jsonpath).exists()) {
        	dumpFile(ETypeFile.JSON);
        }
        loadFile(ETypeFile.JSON);
        
        String jsonpath2=config.getPathFiles().concat("persistence2.json");
        if(!new File(jsonpath2).exists()) {
        	dumpFile(ETypeFile.JSON2);
        }
        loadFile(ETypeFile.JSON2);
	}
	
	//0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000
	public boolean exist(String name, String password) {
		if(this.ListEmployees.isEmpty()) {
			addusers();
            dumpFile(ETypeFile.PLAIN);
		}
		
		for(Employee e: ListEmployees) {
			if(e.getNameEmployee().equals(name) && e.getPassword().equals(password)) {
				return true;
			}
		}
		return false;
	}
	
	public void addusers() {
	
		Employee e1= new Employee("admin", "123");
		Employee e2= new Employee("admin2", "123");
		this.ListEmployees.add(e1);
		this.ListEmployees.add(e2);
		
	}
	
		
	
	public String addHabitacion(int id, int type) {
		
		TypeRoom typeOfRoom=null;
		if(type==1) {
			typeOfRoom = TypeRoom.Simpleroom;
		}else if (type==2) {
			typeOfRoom = TypeRoom.Doubleroom;
		}else if(type==3){
			typeOfRoom = TypeRoom.Suiteroom;
		}else {
			return "error the indice of type-room should be 1,2 or 3 try again";
			
		}
		if(typeOfRoom==null){
			return "error with type-room try again";
		}
		
		Estado est = Estado.Available;
		
		String employee;
		if(nameEmployee!="") {
			employee = nameEmployee;
		}else {
			return "name employee empty";
		}
		
		if(this.existroom(id)) {
			return "the room already exist";
		}
	
		if(this.ListRooms.add(new RoomHotel(id, typeOfRoom, est, employee))) {
			dumpFileJson();
			return "room created succesfully";
			
		}
		return "have ocurred an error dont saved";
	}
	
	
	
	public boolean existroom(int numberRoom) {
		boolean rta= false;
		for (RoomHotel rr: ListRooms) {
			if(rr.getRoomNumber()==numberRoom) {
				rta=true;
			}
		}
		
		return rta;
	}
	
	public String seeRooms() {
		String list = "";
		if(this.ListRooms.isEmpty()) {
			list="list empty";
		}
		for (RoomHotel r : ListRooms) {
			list += r.toString() + "/n";
		}
		
		return list;
	}
	
	
	public boolean verifyDisponibility(int numberRoom) {
		
		for (RoomHotel rom : ListRooms) {
			if(rom.getRoomNumber()==numberRoom) {
				if(rom.getEstado().equals(Estado.Available)) {
					return true;
			
			}
		}
		
		
		}
		
		return false;
		
	}
	

	
	public boolean addReservation(String reservationCode, LocalDateTime entryDate, String customerName,int numberRoom) {
		boolean deleted=false;
		LocalDateTime departure = null;
		boolean added = false;
		
		
		if(ListRooms.isEmpty()) {
			return added;
		}
		
		for (RoomHotel rom : ListRooms) {
			if(rom.getRoomNumber()==numberRoom) {
				if(rom.getEstado().equals(Estado.Busy)) {
					return added;
				}else {
				rom.setEstado(Estado.Busy);
				dumpFileJson();
				this.ListReservations.add(new Reservation(reservationCode, entryDate, departure, customerName ,numberRoom , deleted));
				dumpFileJson2();
				added=true;
				break;
				}
			}
		}
		
		return added;
	}
	
	public String seeReservations() {
		String reservations="";
		if(this.ListReservations.isEmpty()) {
			reservations="list is empty";
			return reservations;
		}
		return reservations;
	}
	

	public LocalDateTime parseAndValidateDate(String input) {
	    String[] parts = input.split(",");
	    
	   
	    if (parts.length != 6) return null;

	    int[] values = new int[6];

	    for (int i = 0; i < 6; i++) {
	        try {
	            values[i] = Integer.parseInt(parts[i].trim());
	        } catch (NumberFormatException e) {
	            return null;
	        }
	    }

	    int year = values[0];
	    int month = values[1];
	    int day = values[2];
	    int hour = values[3];
	    int minute = values[4];
	    int second = values[5];

	    try {
	        return LocalDateTime.of(year, month, day, hour, minute, second);
	    } catch (DateTimeException e) {
	        return null; 
	    }
	}
	
	

	public String ExistReservation(String code) {
	    for (Reservation r : ListReservations) {
	        if(r.getReservationCode().equals(code) && !r.isDeleted()) {
	            return "alright exist an reservation with that code try again";
	        }
	    }
	    return "no problem";
	}

	public String deleteReservation(String del) {
	    Reservation reservation = null;
	    int room = 0;

	    for (int i = ListReservations.size() - 1; i >= 0; i--) {
	        Reservation r = ListReservations.get(i);
	        if (del.equals(r.getReservationCode()) && !r.isDeleted()) {
	            reservation = r;
	            room = r.getNumberRoom();
	            break;
	        }
	    }

	    if (reservation == null) {
	        return "reservation dont finded try again";
	    }

	    reservation.setDeleted(true);

	    for (RoomHotel rh : ListRooms) {
	        if (rh.getRoomNumber() == room && rh.getEstado().equals(Estado.Busy)) {
	            rh.setEstado(Estado.Available);
	            dumpFileJson();
	        }
	    }

	    dumpFileJson2();
	    return "deleted succesfully";
	}

	public String updateReservation(String codeReservation, LocalDateTime departure) {

	    Reservation reservation = null;
	    for (Reservation r : ListReservations) {
	        if (r.getReservationCode().equals(codeReservation) && !r.isDeleted()) {
	            reservation = r;
	            break;
	        }
	    }

	    if (reservation == null) {
	        return "reservation dont finded try again";
	    }

	    if (reservation.getDeparture() != null) {
	        return "alright exist a date of departure";
	    }

	    if (reservation.getEntryDate().isAfter(departure)) {
	        return "departure cant be before entrydate try again";
	    }

	    reservation.setDeparture(departure);

	    for (RoomHotel room : ListRooms) {
	        if (room.getRoomNumber() == reservation.getNumberRoom()) {
	            room.setEstado(Estado.Available);
	            break;
	        }
	    }

	    dumpFileJson();
	    dumpFileJson2();

	    return "updated succesfully";
	}

	
	
	
	
	public boolean existReservation(String codereserva) {
		for (Reservation r : ListReservations) {
			if(codereserva.equals(r.getReservationCode())) {
				return true;
			
			}
			
		}
		
		return false;
	}
		
	
	
	
//0000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000
	@Override
	public void dumpFile(ETypeFile etypeFile) {
		if(etypeFile.equals(ETypeFile.PLAIN)) {
			String ruta=config.getPathPLAIN();
			dumpFilePlain(ruta, null);
		}
		
		if(etypeFile.equals(ETypeFile.JSON)) {
			dumpFileJson();
		}
		
		if(etypeFile.equals(ETypeFile.JSON2)) {
			dumpFileJson2();
		}
		
	}


	@Override
	public void loadFile(ETypeFile etypeFile) {
		if(etypeFile.equals(ETypeFile.PLAIN)) {
			String ruta=config.getPathPLAIN();
			loadFilePlain(ruta);
		}
		
		
		if(etypeFile.equals(ETypeFile.JSON)) {
			loadFileJSON();
		}
		
		if(etypeFile.equals(ETypeFile.JSON2)) {
			loadFileJSON2();
		}
		
	}
		
//000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000
	
	private void dumpFilePlain(String ruta, String fullPath) {
		StringBuilder rutaArchivo = new StringBuilder();
		if(fullPath!=null) {
			rutaArchivo.append(fullPath);
		}else {
			rutaArchivo.append(config.getPathFiles());
			rutaArchivo.append(ruta);
			
		}
		List<String> records=new ArrayList<>();
		for(Employee rg: this.ListEmployees) {
			StringBuilder content=new StringBuilder();
			content.append(rg.getNameEmployee()).append(CommonConstants.SEMICOLON);
			content.append(rg.getPassword());
			records.add(content.toString());
		}
		this.writer(rutaArchivo.toString(), records);
	}
	
	private void loadFilePlain(String ruta) {
		List<String> contentinline = reader(config.getPathFiles().concat(ruta));
		contentinline.forEach(row -> {StringTokenizer tokens=new StringTokenizer(row, CommonConstants.SEMICOLON);
		while(tokens.hasMoreElements()) {
			String name = tokens.nextToken();
			String password = tokens.nextToken();
			
			this.ListEmployees.add(new Employee(name, password));
		}
			
		});
		
	}
	
	
	
	private void dumpFileJson() {
	    String ruta = config.getPathFiles().concat(config.getPathJSON());
	    List<String> records = new ArrayList<>();
	    records.add("[");
	    int contador = 0;
	    int total = ListRooms.size();

	    for (RoomHotel r : ListRooms) {
	        StringBuilder json = new StringBuilder();
	        json.append("{");
	        json.append("\"roomNumber\":").append(r.getRoomNumber()).append(",");
	        json.append("\"typeOfRoom\":\"").append(r.getTypeOfRoom()).append("\",");
	        json.append("\"estado\":\"").append(r.getEstado()).append("\",");
	        json.append("\"employeeName\":\"").append(r.getEmployeeName()).append("\"");
	        json.append("}");

	        contador++;
	        if (contador < total) json.append(",");
	        records.add(json.toString());
	    }

	    records.add("]");
	    writer(ruta, records);
	}


	
	private String escape(String value) {
	    if (value == null) return "";
	    return value.replace("\\", "\\\\").replace("\"", "\\\"");
	}
	
	
	private void loadFileJSON() {
		List<String> contentInLine = this.reader(
				config.getPathFiles().concat(config.getPathJSON()))
				.stream().filter(line -> !line.equals("[") && !line.equals("]") &&
						!line.equals(CommonConstants.BREAK_LINE) &&
						!line.trim().isEmpty() && !line.trim().isBlank())
				.collect(Collectors.toList());
		for(String line: contentInLine) {
			line = line.replace("{", "").replace("},", "").replace("}", "");
			StringTokenizer tokens = new StringTokenizer(line, ",");
			while(tokens.hasMoreElements()){
				int numero = Integer.parseInt( this.escapeValue(tokens.nextToken().split(":")[1]));
			    TypeRoom tr = TypeRoom.valueOf(this.escapeValue(tokens.nextToken().split(":")[1]));
			    Estado es = Estado.valueOf(this.escapeValue(tokens.nextToken().split(":")[1]));
				String name = this.escapeValue(tokens.nextToken().split(":")[1]);



		            this.ListRooms.add(new RoomHotel(numero,tr,es,name));
		       
			}
		}
	}
	
	private String escapeValue(String value) {
		return value.replace("\"", "");
	}
	
	
	
	private void dumpFileJson2() {
	    String ruta = config.getPathFiles().concat(config.getPathJSON2());
	    List<String> records = new ArrayList<>();

	    records.add("[");
	    int contador = 0;
	    int total = ListReservations.size();

	    for (Reservation r : ListReservations) {
	        StringBuilder json = new StringBuilder();
	        json.append("{");

	        json.append("\"reservationCode\":\"").append(r.getReservationCode()).append("\",");
	        json.append("\"entryDate\":\"").append(r.getEntryDate().toString()).append("\",");
	        json.append("\"departureDate\":").append(r.getDeparture() != null ? "\"" + r.getDeparture().toString() + "\"" : "null").append(",");
	        json.append("\"customerName\":\"").append(r.getCustomerName()).append("\",");
	        json.append("\"numberRoom\":").append(r.getNumberRoom()).append(",");
	        json.append("\"deleted\":").append(r.isDeleted());
	        json.append("}");

	        contador++;
	        if (contador < total) json.append(",");

	        records.add(json.toString());
	    }

	    records.add("]");
	    writer(ruta, records);
	}


	
	
	private void loadFileJSON2() {
	    List<String> contentInLine = this.reader(
	            config.getPathFiles().concat(config.getPathJSON2()))
	            .stream()
	            .filter(line -> !line.equals("[") && !line.equals("]"))
	            .filter(line -> !line.trim().isEmpty() && !line.trim().isBlank())
	            .collect(Collectors.toList());
	    for (String line : contentInLine) {
	        line = line.replace("{", "").replace("},", "").replace("}", "");
	        String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
	        String code = escapeValue(parts[0].split(":", 2)[1]);
	        LocalDateTime entry = LocalDateTime.parse(escapeValue(parts[1].split(":", 2)[1]));
	        String depRaw = escapeValue(parts[2].split(":", 2)[1]);
	        LocalDateTime departure = depRaw.equals("null") ? null : LocalDateTime.parse(depRaw);
	        String customerName = escapeValue(parts[3].split(":", 2)[1]);
	        int numberRoom = Integer.parseInt(escapeValue(parts[4].split(":", 2)[1]));
	        boolean deleted = Boolean.parseBoolean(escapeValue(parts[5].split(":", 2)[1]));
	        ListReservations.add(
	                new Reservation(code, entry, departure, customerName, numberRoom, deleted));
	    }
	}



	public List<RoomHotel> getListRooms() {
		return ListRooms;
	}

	public void setListRooms(List<RoomHotel> listRooms) {
		ListRooms = listRooms;
	}

	public List<Reservation> getListReservations() {
		return ListReservations;
	}

	public void setListReservations(List<Reservation> listReservations) {
		ListReservations = listReservations;
	}

	public String getNameEmployee() {
		return nameEmployee;
	}

	public void setNameEmployee(String nameEmployee) {
		this.nameEmployee = nameEmployee;
	}
	
	
	
}
	




