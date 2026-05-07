package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {
 
	
	@Test(groups= {"Smoke"})
	public void ploan() {
		System.out.println("here am");
	}
	@BeforeTest
	public void prerequiste() {
		
		System.out.println("i will execute this first");
	}

}
