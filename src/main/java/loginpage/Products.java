package loginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Products {
    WebDriver driver;

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productsLink;

    public Products(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickOnTheProducts() throws InterruptedException
    {
        productsLink.click();
    }
    
    @FindBy(xpath="//input[@id='search_product']")
	WebElement searchproducts;
	
	@FindBy(xpath="//button[@id='submit_search']")
	WebElement submit_searching;
	
	
	public void searching_product(String sp) throws InterruptedException
	{
		searchproducts.sendKeys(sp);
		Thread.sleep(4000);
		submit_searching.click();
		
	}
    
    
}
