package test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class day3 {

    @BeforeClass
    public void bfclass() {
    	System.out.println("Before executing any method in the class");
    }
    @AfterClass
    public void afclass() {
    	System.out.println("after executing all methods in the class ");
    }
    //we know that there is some bug here so if we do enabled=false testNg will skip this step to execute
	@Test(enabled=false)
	public void Weblogin() {
		
		System.out.println("Weblogin car");
	}
	@Test(dataProvider="getData")
	public void MobileLogincarLoan(String username, String password) {
		
		System.out.println("mobileloginc ar");
		System.out.println(username);
		System.out.println(password);
		
	}
	@BeforeMethod
	public void bfmethod() {
		System.out.println("i will execute before every test method in day 3 class"); 
	}
	@BeforeSuite
	public void bfsuit() {
		System.out.println("before suite");
	}
	//this will get to know that LoginAPICarLoan is depended on Weblogin it will run after running the weblogin
	@Test(dependsOnMethods= {"MobileLogincarLoan"})
	public void LoginAPICarLoan() {
		System.out.println("APIlogin car");
		
	}
	@DataProvider
	public Object[][] getData() {
		//1st combination-username password-good credit history
		//2nd-username password-no credit history
		//3rd-fraudelent credit history
//	  without writing the three test cases separately we can write it once with the use of dataprovider
		Object[][]data=new Object[3][2];
		//3 test cases thats why 3 we put and we are giving username and password 2 inputs for all three so we mentioned 2 3 rows and 2 coloumns
		data[0][0]="firstsetusername";
		data[0][1]="firstpassword";
		//coloums in the row are nothing but values for that particular combination(row)
		//2nd 
		data[1][0]="secondsetusername";
		data[1][1]="secondpassword";
		//3rd
		data[2][0]="thirdsetusername";
		data[2][1]="thirdpassword";
		return data;
		
		
	}
	

}
