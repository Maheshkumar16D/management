package com.example.demo.service;

public abstract class DocumentServiceAB  implements DocumentService{

	
	@Override
	public void readDataFromDb() {
		System.out.println("readData");
		
	}
	
	public String printDocument() {
		readDataFromDb();
		processDataFromDb();
	return	print();
	}
	
	
}
