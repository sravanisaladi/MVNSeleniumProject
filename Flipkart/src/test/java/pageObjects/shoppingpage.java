package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class shoppingpage extends Commonui {
	WebDriver driver;
	public shoppingpage(WebDriver driver)
	{
		this.driver=driver;
	}
	public void logindetails()
	{
		driver.findElement(By.cssSelector(prop.getProperty("mobile"))).sendKeys(prop.getProperty("mobileno"));
		driver.findElement(By.cssSelector(prop.getProperty("pass"))).sendKeys(prop.getProperty("password"));
		driver.findElement(By.cssSelector(prop.getProperty("login"))).click();
	}
	public void search(String a)
	{
		WebElement e=driver.findElement(By.cssSelector(prop.getProperty("search")));
		e.sendKeys(a);
		e.sendKeys(Keys.ENTER);

	}
	public void scroll()
	{
				JavascriptExecutor js=(JavascriptExecutor)driver;
				js.executeScript("window.scrollBy(0,500)");
	}
	public void colorselection()
	{
		driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[1]/div/div/div/section[13]/div")).click();
	}

}
