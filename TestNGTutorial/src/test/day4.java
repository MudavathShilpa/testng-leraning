package test;

import org.testng.annotations.Test;


public class day4 {
	
	@Test
	public void WebloginHomeloan() {
		
		System.out.println("Weblogin Home");
	}
	//if we know that this is taking time to open then we say dont fail till 40sec wait for this time before throwing a error  
	@Test(timeOut=4000)
	public void MobileLoginHomeLoan() {
		
		System.out.println("mobilelogin Home");
		
	}
	@Test
	public void LoginAPIHpmeLoan() {
		System.out.println("APIlogin Home");
		
	}

}
