package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups={"Master","regression"})
	void verify_account_registartion()
	{
		HomePage hp = new HomePage(driver);
		hp.myAccount();
		hp.register();
		
		RegistrationPage regpage= new RegistrationPage(driver);
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString() +"@gmail.com");
		regpage.setTelephone(randomNumbers());
		
		String password=randomAlphaNumberic();
		
		regpage.setPassword(password);
		regpage.setConfPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		String cnfmsg=regpage.getConfirmationMsg();
		
		Assert.assertEquals(cnfmsg, "Your Account Has Been Created!");
		
	}
	
	

}
