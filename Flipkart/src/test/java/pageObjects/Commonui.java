package pageObjects;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Commonui {
	
	WebDriver driver;
	public static Properties prop;
	FileInputStream file;
	public void filerefer() throws IOException
	{
		prop=new Properties();
		file=new FileInputStream("C:\\Users\\SS20282379\\eclipse-workspace\\Flipkart\\src\\test\\java\\Resources\\input.properties");
		prop.load(file);
	}
	public WebDriver driverInIt(String url)
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		return driver;
	}

}
