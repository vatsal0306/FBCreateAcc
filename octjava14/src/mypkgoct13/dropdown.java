package mypkgoct13;

import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdown {

	
			
	
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		//driver.findElement(By.partialLinkText("Forgot password")).click();
		driver.findElement(By.linkText("Create new account")).click();

		driver.findElement(By.xpath("//input[@autocomplete='given-name']")).sendKeys("vatsal"); //First name 
		
		driver.findElement(By.xpath("//input[@autocomplete='family-name']")).sendKeys("pandya"); //Last name

		driver.findElement(By.xpath("//div[@role='combobox' and @aria-label='Select Month']")).sendKeys(Keys.ENTER);  //Month
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='option' and normalize-space()='June']")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='combobox' and @aria-label='Select Day']")).sendKeys(Keys.ENTER); // Day
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='option' and normalize-space()='3']")).click();
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='combobox' and @aria-label='Select Year']")).sendKeys(Keys.ENTER);//Year
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@role='option' and normalize-space()='2000']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[text()='Select your gender']/ancestor::div[@role='combobox']")).sendKeys(Keys.ENTER); //Gender
		driver.findElement(By.xpath("//div[@role='option' and normalize-space()='Male']")).click();


		
		driver.findElement(By.xpath("//input[@aria-label='Mobile number or email']")).sendKeys("test@vatsal.com");		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("QAAuto#123");

		
		driver.findElement(By.linkText("Privacy Policy")).click();
		driver.findElement(By.linkText("Terms")).click();
		driver.findElement(By.linkText("Cookies Policy")).click();
		driver.findElement(By.linkText("Learn more")).click();
		driver.findElement(By.linkText("Learn why we ask for your contact information")).click();
		
		Thread.sleep(3000);
		String original = driver.getWindowHandle();   // to close the opened external links
		for (String tab : driver.getWindowHandles()) {
		    if (!tab.equals(original)) {
		        driver.switchTo().window(tab).close();
		    }
		}
		driver.switchTo().window(original);
		
		driver.findElement(By.xpath("//span[text()='Submit']/ancestor::div[@role='none'][last()]")).click(); //Submit 
		//driver.close();


	}

}
