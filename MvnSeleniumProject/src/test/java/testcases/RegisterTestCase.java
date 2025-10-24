package testcases;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.CommonUI;
import PageObjects.Registerpage;

public class RegisterTestCase extends CommonUI {
	
	@Test
	public void case2() throws IOException, InterruptedException
	{
	 CommonUI com=new CommonUI();
	 com.filerefer();
	 WebDriver driver=com.driverInIt(prop.getProperty("RegisterURL"),"chrome");
	 driver.manage().window().maximize();
	 Registerpage reg=new Registerpage(driver);
//	 reg.nameDetails("sravani", "saladi");
//	 reg.details();
	 reg.lang();
//	 reg.skills("Adobe Photoshop");
//	 reg.DOB();
//	 reg.password("2abf","2abf");
//	 reg.filechoose();
//	 reg.jcscroll();
//	 reg.country("India");
//	 Thread.sleep(1000);
//	 reg.submit();
	 Thread.sleep(1000);
//	 reg.refresh();
	 
	}
	
//	@Test
//	public void case3() throws IOException, InterruptedException
//	{
//	 CommonUI com=new CommonUI();
//	 com.filerefer();
//	 WebDriver driver=com.driverInIt(prop.getProperty("RegisterURL"),"chrome");
//	 driver.manage().window().maximize();
//	 Assert.assertTrue(driver.getTitle().equals("Register"));
//	 Registerpage reg=new Registerpage(driver);
//	 reg.nameDetails("ashish", "sharma");
//	 reg.details();
//	 reg.lang();
//	 reg.DOB();
//	 reg.password("1234", "1234");
//	 reg.filechoose();
//	 reg.jcscroll();
//	 reg.skills("Adobe Photoshop");
//	 reg.country("India");
//	 reg.submit();
//	 Thread.sleep(1000);
////	 reg.refresh();
//	}

	

}
