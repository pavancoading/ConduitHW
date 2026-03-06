package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewArticle {
	
	WebDriver driver;
	/*@FindBy(linkText = "New Article")
	WebElement newart;
	
	@FindBy(xpath= "//input[@name = 'title']")
	WebElement title;
	
	@FindBy(xpath="//input[@name='description']")
	WebElement desc;
	
	@FindBy(xpath="//textarea[@name='body']")
	WebElement body;*/
	
	
	public NewArticle(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addArticle() throws InterruptedException {
		
		driver.findElement(By.linkText("New Article")).click();
		driver.findElement(By.xpath("//input[@name = 'title']")).sendKeys("sdfdghcvjhnhhjk");
		driver.findElement(By.xpath("//input[@name='description']")).sendKeys("Hi");
		driver.findElement(By.xpath("//textarea[@name='body']")).sendKeys("Welcome");
	
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		
		
	}

}
