package loginpage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.TestData;

public class AddToCard
{
	public WebDriver driver;

	// public string name="this is the add to prodcut file "

	public AddToCard(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//body[1]/section[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/a[1]")
	WebElement addtocard;
	
	@FindBy(xpath="//u[normalize-space()='View Cart']")
	WebElement viewcard;
	
	
	@FindBy(xpath="//a[normalize-space()='Proceed To Checkout']")
	WebElement proceedtocheckout;
	
	
	@FindBy(xpath="//textarea[@name='message']")
	WebElement textbox;
	
	@FindBy(xpath="//a[normalize-space()='Place Order']")
	WebElement orderplacedbutton;
	
	@FindBy(xpath="//input[@name='name_on_card']")
	WebElement cardname;
	
	@FindBy(xpath="//input[@name='card_number']")
	WebElement cardNumber;
	
	@FindBy(xpath="//input[@placeholder='ex. 311']")
	WebElement cvv;
	
	@FindBy(xpath="//input[@placeholder='MM']")
	WebElement month;
	
	@FindBy(xpath="//input[@placeholder='YYYY']")
	WebElement year;
	
	@FindBy(xpath="//button[@id='submit']")
	WebElement makepayment;
	

	
	
	public void addtoCardFunctionality()
	{
		addtocard.click();
	}
	
	public void viewcardfunctionality()
	{
		viewcard.click();
	}
	
	public void proceedtocheckout()
	{
		proceedtocheckout.click();
	}
	
	public void message()
	{
		textbox.sendKeys("Hii this the first order ");		
	}
	
	public void placedTheOrder()
	{
		orderplacedbutton.click();
	}
	
	public void cardHolderName(String cardholdernames)
	{
	    cardname.sendKeys(cardholdernames); // Yahan `cardholdernames` null nahi hona chahiye
	        
	}
	
	public void cardDetails() throws InterruptedException
	{
		Thread.sleep(2000);
		cardNumber.sendKeys(TestData.cardNumberValue);
		Thread.sleep(2000);
		cvv.sendKeys(TestData.cvvValue);
		Thread.sleep(2000);
		month.sendKeys(TestData.monthValue);
		Thread.sleep(2000);
		year.sendKeys(TestData.yearValue);
		Thread.sleep(2000);
		makepayment.click();		
	}
}
