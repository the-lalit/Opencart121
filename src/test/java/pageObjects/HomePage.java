package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) 
	{
		super(driver);
	}
	
	//snookcook1@yopmailcom abc1234 ---for login page
	@FindBy (xpath="//span[normalize-space()='My Account']") WebElement Myaccount;
	@FindBy (xpath="//a[normalize-space()='Register']") WebElement Register;
	@FindBy (xpath="//a[text()='Login']") WebElement LinkLogin;
	
	
	public void myAccount()
	{
		Myaccount.click();
	}
	public void register()
	{
		Register.click();
	}
	public void login()
	{
		LinkLogin.click();
	}
	

}
