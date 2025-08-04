package demoClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class LoginTest extends Base {
	@Test
	public void Correctlogin() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement userName = driver.findElement(By.cssSelector("input.form-control[placeholder='Username']"));
		userName.sendKeys("admin");
	
		WebElement password = driver.findElement(By.cssSelector("input.form-control[placeholder='Password']"));
		password.sendKeys("admin");
		WebElement signbutton = driver.findElement(By.xpath("//button[text( )='Sign In']"));
		signbutton.click();
	
		
	}
	@Test
	public void CorrectusernameandIncorrectpassword() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement userName = driver.findElement(By.cssSelector("input.form-control[placeholder='Username']"));
		userName.sendKeys("admin");
	
		WebElement password = driver.findElement(By.cssSelector("input.form-control[placeholder='Password']"));
		password.sendKeys("12345");
		WebElement signbutton = driver.findElement(By.xpath("//button[text( )='Sign In']"));
		signbutton.click();
		
	}
	@Test
	public void IncorrectusernameAndCorrectpassword() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement userName = driver.findElement(By.cssSelector("input.form-control[placeholder='Username']"));
		userName.sendKeys("Ashin");
	
		WebElement password = driver.findElement(By.cssSelector("input.form-control[placeholder='Password']"));
		password.sendKeys("admin");
		WebElement signbutton = driver.findElement(By.xpath("//button[text( )='Sign In']"));
		signbutton.click();
		
		
	}
	@Test
	public void usernameAndPasswordIncorrect() {
		driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		WebElement userName = driver.findElement(By.cssSelector("input.form-control[placeholder='Username']"));
		userName.sendKeys("Ashin");
	
		WebElement password = driver.findElement(By.cssSelector("input.form-control[placeholder='Password']"));
		password.sendKeys("12345");
		WebElement signbutton = driver.findElement(By.xpath("//button[text( )='Sign In']"));
		signbutton.click();
		
	}
	
	

}
