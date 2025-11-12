package com.edu.uptc.config;

import java.io.IOException;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.Objects;

public class Config {
	
	private static Config config;
	
	private String pathFiles;
	private String pathCSV;
	private String pathXML;
	private String pathPLAIN;
	private String pathSER;
	private String pathJSON;
	private String pathJSON2;
	
	private Properties properties;
	
	public Config() {
		this.properties=new Properties();
		try(FileInputStream enter=new FileInputStream("resources/config/appconfig.properties")){
			properties.load(enter);
			this.pathFiles = properties.getProperty("path.files");
			this.pathPLAIN = properties.getProperty("path.plain");
			this.pathXML = properties.getProperty("path.xml");
			this.pathCSV = properties.getProperty("path.csv");
			this.pathSER = properties.getProperty("path.ser");
			this.pathJSON = properties.getProperty("path.json");
			this.pathJSON2 = properties.getProperty("path.json2");
			
		}catch(IOException e){
			System.err.println("no se encuentra la ruta del archivo");
		}
	}
	
	public static Config getInstance() {
		if(Objects.isNull(config)) {
			config=new Config();		
		}
		return config;
	}

	public String getPathFiles() {
		return pathFiles;
	}

	public void setPathFiles(String pathFiles) {
		this.pathFiles = pathFiles;
	}

	public String getPathCSV() {
		return pathCSV;
	}

	public void setPathCSV(String pathCSV) {
		this.pathCSV = pathCSV;
	}

	public String getPathXML() {
		return pathXML;
	}

	public void setPathXML(String pathXML) {
		this.pathXML = pathXML;
	}

	public String getPathPLAIN() {
		return pathPLAIN;
	}

	public void setPathPLAIN(String pathPLAIN) {
		this.pathPLAIN = pathPLAIN;
	}

	public String getPathSER() {
		return pathSER;
	}

	public void setPathSER(String pathSER) {
		this.pathSER = pathSER;
	}

	public String getPathJSON() {
		return pathJSON;
	}

	public void setPathJSON(String pathJSON) {
		this.pathJSON = pathJSON;
	}

	public String getPathJSON2() {
		return pathJSON2;
	}

	public void setPathJSON2(String pathJSON2) {
		this.pathJSON2 = pathJSON2;
	}
	
	
	
	
	

}
