package Utils;


import java.io.FileOutputStream;
import java.io.IOException;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import java.io.PrintStream;
import java.io.FileInputStream;
import java.util.Properties;


public class BaseTest {
	
	public static RequestSpecification  Requestspec() throws IOException {
		
		PrintStream log = new PrintStream(new FileOutputStream("logfile.txt"));
		RequestSpecification res =new RequestSpecBuilder().setBaseUri(GetProperties("environment"))
				.addHeader("x-api-key", "reqres-free-v1")
				.addFilter(RequestLoggingFilter.logRequestTo(log))
				.addFilter(ResponseLoggingFilter.logResponseTo(log))
				.build();
		
		return res;
		
	}
	
	public static String GetProperties(String Key) throws IOException {
		FileInputStream fi = new FileInputStream("C:\\Users\\satya\\OneDrive\\Documents\\RestAPI\\APIFramework\\src\\test\\java\\Utils\\GlobalProperties.properties");
		Properties prop = new Properties();
		prop.load(fi);
		

		return	prop.getProperty(Key);
		
		
		
		 
		
		
		
	}

}
