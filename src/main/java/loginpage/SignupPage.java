package loginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupPage
{
	public WebDriver driver;
	public SignupPage(WebDriver driver)
	{
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	// click for login or SignUp
	
	@FindBy(xpath="//a[normalize-space()='Signup / Login']")
	WebElement click_for_login;

	public void click_for_Register() throws InterruptedException
	{
		Thread.sleep(2000);
		click_for_login.click();
	}
	
	// Filling the Details for Creating new User
	
	
	@FindBy(xpath="//input[@placeholder='Name']")
	WebElement name;
	@FindBy(xpath="//input[@data-qa='signup-email']")
	WebElement email;
	@FindBy(xpath="//button[normalize-space()='Signup']")
	WebElement signup_button;
	
	public void NewUserSignup(String username,String emailid)
	{
		name.sendKeys(username);
		email.sendKeys(emailid);
	}
	
	public void clicked_button()
	{
		signup_button.click();
	}
	
	// click for Creating New User
	
	@FindBy(xpath="//input[@id='id_gender1']")
	WebElement gender;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	
	@FindBy(xpath="//select[@id='days']")
	WebElement days;
	
	@FindBy(xpath="//select[@id='months']")
	WebElement months;
	
	@FindBy(xpath="//select[@id='years']")
	WebElement year;
	
	@FindBy(xpath="//input[@id='newsletter']")
	WebElement newslatter;
	
	@FindBy(xpath="//input[@id='optin']")
	WebElement option;
	
	@FindBy(xpath="//input[@id='first_name']")
	WebElement firstname;
	
	@FindBy(xpath="//input[@id='last_name']")
	WebElement lastname;
	
	@FindBy(xpath="//input[@id='company']")
	WebElement companyname;
	
	@FindBy(xpath="//input[@id='address1']")
	WebElement address1;
	
	@FindBy(xpath="//input[@id='address2']")
	WebElement address2;
	
	@FindBy(xpath="//select[@id='country']")
	WebElement country;
	
	@FindBy(xpath="//input[@id='state']")
	WebElement state;
	
	@FindBy(xpath="//input[@id='city']")
	WebElement city;
	
	@FindBy(xpath="//input[@id='zipcode']")
	WebElement zipcode;
	
	@FindBy(xpath="//input[@id='mobile_number']")
	WebElement phonenumber;
	
	@FindBy(xpath="//button[normalize-space()='Create Account']")
	WebElement create_account;
	

	
	public void select_gender()
	{
		gender.click();
	}
	
	public void setPassword(String pass)
	{
		password.sendKeys(pass);
	}
	
	
	public void select_date()
	{
		days.sendKeys("10");
		months.sendKeys("October");
		year.sendKeys("1998");
	}
	
	
	public void newslatter()
	{
		newslatter.click();
	}
	
	
	public void option()
	{
		option.click();
	}
	
	public void setFirstName(String fname)
	{
		firstname.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		lastname.sendKeys(lname);
	}
	
	
	public void setCompanyName(String compname)
	{
		companyname.sendKeys(compname);	
	}
	
	public void setAddress(String add1,String add2)
	{
		address1.sendKeys(add1);
		address2.sendKeys(add2);
	}
	
	public void SelectCountry()
	{
		country.click();
	}
	
	
	public void SelectState(String states)
	{
		state.sendKeys(states);
	}
		
	public void SelectCity(String cities)
	{
		city.sendKeys(cities);
	}
	
	public void setZipCode(String code)
	{
		zipcode.sendKeys(code);
	}
	
	public void phonenumber(String mobilenumber)
	{
		phonenumber.sendKeys(mobilenumber);
	}
	
	public void Create_Account()
	{
		create_account.click();
	}
	
}
