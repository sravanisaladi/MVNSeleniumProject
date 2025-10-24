package Testcase;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageObjects.Commonui;
import pageObjects.shoppingpage;

public class shopping extends Commonui {
	@Test
	
	public void shopping() throws IOException, InterruptedException {
		Commonui com=new Commonui();
		com.filerefer();
		WebDriver driver=com.driverInIt(prop.getProperty("url"));
		shoppingpage shop=new shoppingpage(driver);
		Thread.sleep(1000);
		shop.logindetails();
		shop.search(" libas kurtas");
		shop.scroll();
		shop.colorselection();
	}

	

}
