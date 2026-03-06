package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	@FindBy(xpath = "//input[@name='email']")
	WebElement email;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement pwd;
	
	@FindBy(xpath="//button[contains(text(),'Login')]")
	WebElement btn;
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	
	//Action
	public void loginIntoApp(String struser, String strpwd) {
		email.sendKeys(struser);
		pwd.sendKeys(strpwd);
		btn.click();
	}
	
	
	

}
