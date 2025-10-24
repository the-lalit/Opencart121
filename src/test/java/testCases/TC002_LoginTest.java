package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	
	@Test (groups={"Master","sanity"})
	public void verify_login()
	{
		try
		{
		//homepage
		HomePage hp= new HomePage(driver);
		hp.myAccount();
		hp.login();
		
		//loginpage
		LoginPage lp= new LoginPage(driver);
		lp.loginTxtEmail(p.getProperty("email"));
		lp.loginTxtPwd(p.getProperty("password"));
		lp.loginClick();
		
		//myaccountpage
		MyAccountPage mp= new MyAccountPage(driver);
		boolean targetpage= mp.isMyAccountPageexists();
		
		//Assert.assertEquals(targetpage, true, "Login failed");
		Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
	}

}
