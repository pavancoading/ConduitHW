package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class DeleteArticle {
	
	WebDriver driver;
	 public DeleteArticle(WebDriver driver) {
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	 }
	 
	 public void delete() {
		 driver.findElement(By.xpath("//i[@class='ion-trash-a']")).click();
		 driver.switchTo().alert().accept();
	 }

}
