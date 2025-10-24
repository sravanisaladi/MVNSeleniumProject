package PageObjects;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CommonUI {
	WebDriver driver;
	public static Properties prop;
	FileInputStream file;
	public void filerefer() throws IOException
	{
		prop=new Properties();
		file=new FileInputStream("C:\\Users\\SS20282379\\eclipse-workspace\\MvnSeleniumProject\\src\\test\\java\\Resources\\input.properties");
		prop.load(file);
	}
	
	public WebDriver driverInIt(String url,String browser) {
		if(browser.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", "D:\\chromedriver1\\chromedriver1.exe");
		driver = new ChromeDriver();
		}
		else if(browser.equals("firefox"))
		{
			
		}
		driver.get(url);
		return driver;
	}

}
