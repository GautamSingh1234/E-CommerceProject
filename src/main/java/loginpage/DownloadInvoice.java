package loginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class DownloadInvoice
{
	public WebDriver driver;
	public DownloadInvoice(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="(//a[normalize-space()='Download Invoice'])[1]")
	WebElement download;
	
	public void download()
	{
		download.click();
	}
}
