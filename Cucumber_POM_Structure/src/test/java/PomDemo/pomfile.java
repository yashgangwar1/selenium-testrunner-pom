package PomDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class pomfile {
	WebDriver driver;
	
	By txtusername = By.id("user-name");
	By txtpassword = By.id("password");
	By btn_login = By.id("login-button");
	
	public pomfile (WebDriver driver) {
		this.driver = driver;
	}
	
	public void enterUsername(String name) {
		driver.findElement(txtusername).sendKeys(name);
	}
	
	public void enterPassword(String password) {
		driver.findElement(txtpassword).sendKeys(password);
	}
	
	public void clicklogin() {
		driver.findElement(btn_login).click();
	}
	
	
}
