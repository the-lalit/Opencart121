package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public WebDriver driver;
	public Properties p;
	
	@BeforeClass (groups={"Master","sanity","regression"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
		
		//loading config.properties file
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		switch(br.toLowerCase())
		{
		case "chrome": driver=new ChromeDriver(); break;
		case "edge": driver=new EdgeDriver(); break;
		case "firefox": driver=new FirefoxDriver(); break;
		default:System.out.println("invalid broweser"); return;
		}
		
		
		//driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(p.getProperty("appURL")); //reading uRL from properties file
		//driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
	}
	@AfterClass
	void tearDown()
	{
		//driver.quit();
	}
	
	public String randomString()
	{
		String genratedString=RandomStringUtils.randomAlphabetic(5);  //it is java in build method and class 
		return genratedString;
	}
	public String randomNumbers()
	{
		String genratedNumber=RandomStringUtils.randomNumeric(10);  //it is java in build method and class 
		return genratedNumber;
	}
	public String randomAlphaNumberic()
	{
		String genratedString=RandomStringUtils.randomAlphabetic(3);
		String genratedNumber=RandomStringUtils.randomNumeric(3);  //it is java in build method and class 
		return (genratedString+"@"+genratedNumber);
	}

}
