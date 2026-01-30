package PomDemo;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class mainfile {
	WebDriver driver = null;
	pomfile login;
	
	@Given("browser is ready to open")
	public void  browser_open() {
		System.out.println("Browser is opened");
		driver = new ChromeDriver();
	}
	
	
	@When("user is on login page")
	public void  on_loginpage() {
		driver.get("https://www.saucedemo.com/");
	}
	
	@And("^user enters (.*) and (.*)$")
	public void enter_nameandpass(String name, String password) {
		login = new pomfile(driver);
		login.enterUsername(name);
		login.enterPassword(password);
		
	}
	@Then("click on login")
	public void click_login() throws InterruptedException {
		login = new pomfile(driver);
		login.clicklogin();
		Thread.sleep(1000);
		driver.close();
	}
	
}
