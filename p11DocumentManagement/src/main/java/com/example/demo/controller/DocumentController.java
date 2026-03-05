package com.example.demo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.factory.Factory;
import com.example.demo.service.DocumentService;
import com.example.demo.service.PdfService;
import com.example.demo.service.WordService;
@RestController
public class DocumentController {
  @GetMapping("print/{type}")
	String printinvoice(@PathVariable String type) {
	  DocumentService ds =Factory.createObject(type);
	  return ds.printDocument();
	                  
  }
	
	
}
