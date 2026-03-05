package com.example.demo.factory;

import com.example.demo.service.DocumentService;
import com.example.demo.service.PdfService;
import com.example.demo.service.WordService;

public class Factory {

public static DocumentService	createObject(String type) {
		
		if (type.equals("pdf")) {
         return new PdfService();			
		}
		
		if (type.equals("word")) {
         return new WordService();			
		}
		return null;
		
	
	}
}
