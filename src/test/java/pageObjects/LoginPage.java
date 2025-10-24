package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath="//input[@id=\"input-email\"]") WebElement loginEmail;
	@FindBy (xpath="//input[@id=\"input-password\"]") WebElement loginPass;
	@FindBy (xpath="//input[@class=\"btn btn-primary\"]") WebElement loginBtn;
	
	public void loginTxtEmail(String emailid)
	{
		loginEmail.sendKeys(emailid);
	}
	public void loginTxtPwd(String password)
	{
		loginPass.sendKeys(password);
	}
	public void loginClick()
	{
		loginBtn.click();
	}

}
