package PageObjects;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Registerpage extends CommonUI{
	
WebDriver driver;
	
	public Registerpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
//	public void nameDetails(String fn, String ln)
//	{
//		driver.findElement(By.cssSelector(prop.getProperty("firstN"))).sendKeys(fn);
//		driver.findElement(By.cssSelector(prop.getProperty("lastN"))).sendKeys(ln);
//	}
//	public void details()
//	{
//		driver.findElement(By.cssSelector(prop.getProperty("Address"))).sendKeys("10-0,krishan colony,banglore,517458");
//		driver.findElement(By.cssSelector(prop.getProperty("email"))).sendKeys("abc@gmail.com");
//		driver.findElement(By.cssSelector(prop.getProperty("phone"))).sendKeys("1234567880");
//		driver.findElement(By.cssSelector(prop.getProperty("gender"))).click();
//		driver.findElement(By.cssSelector(prop.getProperty("Hobbies"))).click();
//	}
	public void lang()
	{
		driver.findElement(By.xpath("//div[@id='msdd']")).click();
		List<WebElement> li=(List<WebElement>)driver.findElements(By.xpath(prop.getProperty("Languages")));
		for(WebElement ele:li) {
			driver.findElement(By.xpath("//*[contains(text(), 'English')]")).click();
		}
	}

//	public void jcscroll()
//	{
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,500)");
//	}
//	
//	public void skills(String sk)
//	{
//		Select sel=new Select(driver.findElement(By.xpath(prop.getProperty("skills"))));
//		sel.selectByValue(sk);
//	}
//	
//	public void country(String coun)
//	{
//		WebElement e=driver.findElement(By.xpath(prop.getProperty("country")));
//		e.sendKeys(coun);
//		e.sendKeys(Keys.ENTER);
//	}
//	public void DOB()
//	{
//		driver.findElement(By.xpath(prop.getProperty("Date"))).sendKeys("4");
//		driver.findElement(By.xpath(prop.getProperty("month"))).sendKeys("April");
//		driver.findElement(By.xpath(prop.getProperty("year"))).sendKeys("2000");
//	}
//	public void password(String pass,String cpass)
//	{
//		driver.findElement(By.xpath(prop.getProperty("Pass"))).sendKeys(pass);
//		driver.findElement(By.xpath(prop.getProperty("Confirmpass"))).sendKeys(cpass);
//	}
//	public void filechoose()
//	{
//		driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\SS20282379\\Pictures\\Camera Roll\\Screenshot 2022-10-07 125338.png");
////		driver.findElement(By.id(prop.getProperty("choosefile"))).sendKeys("C:\\Users\\SS20282379\\Pictures\\Camera Roll\\Screenshot 2022-10-07 125338.png");
//	}
//	public void submit()
//	{
//		WebElement su=driver.findElement(By.xpath(prop.getProperty("submit")));
////		WebElement su=driver.findElement(By.xpath("//button[@value='sign up']"));
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click()", su);
//	}
//	public void refresh()
//	{
//		WebElement re=driver.findElement(By.xpath(prop.getProperty("refresh")));
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click()", re);
//	}

}
