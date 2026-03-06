package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class EditArticle {
	WebDriver driver;
	public EditArticle(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void doEdit() {
		driver.findElement(By.xpath("//a[contains(@href,'/editor/') and contains(text(),'Edit Article')]")).click();
		driver.findElement(By.xpath("//input[@name = 'title']")).sendKeys("sdfghjk");
		driver.findElement(By.xpath("//input[@name='description']")).sendKeys("Hi");
		driver.findElement(By.xpath("//textarea[@name='body']")).sendKeys("Welcome to Selenium");
		driver.findElement(By.xpath("//button[contains(text(),'Update Article')]")).click();
	}

}
