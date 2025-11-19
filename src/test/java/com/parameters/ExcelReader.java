package com.parameters;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;

public class ExcelReader {
	WebDriver driver;

	FileInputStream FRead;

	FileOutputStream FWrite;

	XSSFWorkbook wb;

	XSSFSheet sh;

	String firstName, middleName, lastName;

	int empId, otherId;
	
	public void readData() throws IOException{
	

	/*File*/ FRead=new FileInputStream("C:\\Eclipse-Selenium\\Orange_HRM_Project_01\\src\\test\\resource\\ExcelData");

	/*XSSFWorkbook*/ wb=new XSSFWorkbook(FRead);

	/*XSSFSheet*/ sh= wb.getSheet("LoginCredentials");

	/*String*/ firstName=sh.getRow(1).getCell(1).getStringCellValue();// firstName
	/*String*/ middleName=sh.getRow(2).getCell(2).getStringCellValue();// middleName
	/*String*/ lastName=sh.getRow(3).getCell(3).getStringCellValue();// lastName



	System.out.println(firstName);// username
	System.out.println(middleName);//password
	System.out.println(lastName);//5

	}


	





}
