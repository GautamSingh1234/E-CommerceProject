package basehome;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;


public class BaseClass 
{
	public WebDriver driver;
	
	@BeforeTest
	
	public void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		
	}
	
	
	/* @AfterTest
	
	public void close() throws InterruptedException
	{
		Thread.sleep(10000);
		driver.quit();
			
	}
	*/
}
