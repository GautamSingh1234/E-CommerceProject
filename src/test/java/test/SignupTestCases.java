package test;

import org.testng.annotations.Test;


import basehome.BaseClass;
import loginpage.AddToCard;
import loginpage.Continue;
import loginpage.DownloadInvoice;
import loginpage.Products;
import loginpage.SignupPage;
import utils.TestData;

public class SignupTestCases extends BaseClass
{
	
	@Test(priority=1)
	public void Signup_Functionality() throws InterruptedException {
		SignupPage lp = new SignupPage(driver);
		lp.click_for_Register();
		// Dynamic email
		String generatedEmail = "gautam" + System.currentTimeMillis() + "@mailinator.com";
		String generatedPassword = "Gautam@1234";
		String generatename=TestData.name;
		String fname=TestData.firstname;
		String lname=TestData.lastname;
		String companyname=TestData.companyName;
		String state=TestData.state;
		String cityname=TestData.city;
		String pincode=TestData.zipcode;
		String phonenumber=TestData.phoneNumber;
		
		
		// Save in TestData for reuse
		TestData.email = generatedEmail;
		TestData.password = generatedPassword;
		lp.NewUserSignup(generatename, generatedEmail);
		lp.clicked_button();
		lp.select_gender();
		lp.setPassword(generatedPassword);
		lp.select_date();
		lp.newslatter();
		lp.option();
		lp.setFirstName(fname);
		lp.setLastName(lname);
		lp.setCompanyName(companyname);
		lp.setAddress("Ramesh Nagar Delhi ", "Mansarowar Jaipur");
		lp.SelectCountry();
		lp.SelectState(state);
		lp.SelectCity(cityname);
		lp.setZipCode(pincode);
		lp.phonenumber(phonenumber);
		lp.Create_Account();
	}

/*	@Test(priority=2)
	public void LoginFunctionality() throws InterruptedException
	{
		LoginPage login = new LoginPage(driver);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Signup / Login']")).click();
		Thread.sleep(2000);
		login.SetLogin(TestData.email, TestData.password);
	}
*/
	@Test(priority=3)
	public void search() throws InterruptedException
	{
		String cardholdername=TestData.cardholder;
		Products p=new Products(driver);
		Thread.sleep(2000);
		p.clickOnTheProducts();
		Thread.sleep(2000);
		p.searching_product("t-shirt");

		AddToCard add=new AddToCard(driver);
		Thread.sleep(2000);
	
		add.addtoCardFunctionality();
		Thread.sleep(2000);
		add.viewcardfunctionality();
		Thread.sleep(2000);
		add.proceedtocheckout();
		Thread.sleep(2000);
		add.message();
		Thread.sleep(2000);
		add.placedTheOrder();
		add.cardHolderName(cardholdername); // Iske bina mat chhodo
		add.cardDetails();
		
		DownloadInvoice obj=new DownloadInvoice(driver);
		Thread.sleep(4000);
		obj.download();	
		
		Continue obj2=new Continue(driver);
		Thread.sleep(4000);
		obj2.continueShoping();
		
	}
}
