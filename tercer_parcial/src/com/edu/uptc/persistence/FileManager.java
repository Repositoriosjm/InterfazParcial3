package com.edu.uptc.persistence;

import java.io.IOException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.List;
import java.util.ArrayList;
import java.util.StringTokenizer;
import com.edu.uptc.config.*;
import com.edu.uptc.constants.*;


public class FileManager {
	protected Config config;
	
	public FileManager() {
		this.config=Config.getInstance();
	}
	
	private String readFile(String rutename) {
		StringBuilder sb=new StringBuilder();
		try {
			FileReader fr=new FileReader(rutename);
			BufferedReader br=new BufferedReader(fr);
			String linea;
			while((linea= br.readLine())!=null) {
				sb.append(linea).append(CommonConstants.BREAK_LINE);
			}
			br.close();
			fr.close();
		}catch(IOException e){
			e.printStackTrace();
		}
		return sb.toString();
	}
	
	
	public void WriterFile(String ruta, String content) {
		try (BufferedWriter writer=new BufferedWriter(new FileWriter(ruta)))
			{writer.write(content);
			
		}catch(IOException e) {
			e.printStackTrace();	
		}
	}
	
	protected List<String> reader(String ruta) {
		List<String> output=new ArrayList<>();
		StringTokenizer token=new StringTokenizer(this.readFile(ruta), CommonConstants.BREAK_LINE);
		while(token.hasMoreElements()) {
			output.add(token.nextToken());
		}
		return output;
	}
	
	protected void writer(String ruta, List<String>file) {
		StringBuilder stringContent=new StringBuilder();
		file.forEach(reords -> stringContent.append(reords).append(CommonConstants.BREAK_LINE));
		WriterFile(ruta, stringContent.toString());
	}
	
	
	
	
}
