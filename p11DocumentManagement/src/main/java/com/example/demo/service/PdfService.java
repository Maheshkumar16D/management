package com.example.demo.service;
	public class PdfService extends DocumentServiceAB {

	

		@Override
		public void processDataFromDb() {
			// TODO Auto-generated method stub
			System.out.println("ProccessDataforpdf");
		}

		@Override
		public String print() {
			// TODO Auto-generated method stub
			System.out.println("PRINTPDF");
			
			return "pdf";
		}

		

		

	}
