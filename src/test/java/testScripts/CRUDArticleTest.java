package testScripts;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.TestBase;
import pages.DeleteArticle;
import pages.EditArticle;
import pages.LoginPage;
import pages.NewArticle;

public class CRUDArticleTest {
	
	WebDriver driver;
	LoginPage loginpage;
	NewArticle newarticle;
	EditArticle editarticle;
	DeleteArticle deletearticle;
	
	@BeforeTest
	public void setup() {
		TestBase.initDriver();
		driver = TestBase.getDriver();
		TestBase.openUrl("https://conduit-realworld-example-app.fly.dev/#/login");
		loginpage = new LoginPage(driver);
		newarticle = new NewArticle(driver);
		editarticle = new EditArticle(driver);
		deletearticle = new DeleteArticle(driver);
		
	}
	
	@Test(priority=1)
	public void validLogInTest() {
		loginpage.loginIntoApp("pavan888222@gmail.com", "@Pavan#08");
	}
	
	@Test(priority=2)
	public void articleTest() throws InterruptedException {
		newarticle.addArticle();
		
	}
	
	@Test(priority=3)
	public void editTest() {
		editarticle.doEdit();
	}
	
	@Test(priority=4)
	public void deleteTest() {
		deletearticle.delete();
	}

}
