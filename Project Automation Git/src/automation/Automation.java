package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Automation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
             
		System.out.println("System launching");
		System.setProperty("webdriver.gecko.driver","C:\\Users\\hp\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://magento.softwaretestingboard.com/");
		
		driver.findElement(By.partialLinkText("Create")).click();
		driver.findElement(By.name("firstname")).sendKeys("SUMIN");
		driver.findElement(By.name("lastname")).sendKeys("Raj");
		driver.findElement(By.name("email")).sendKeys("suminraj08@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Portal8*");
		driver.findElement(By.name("password_confirmation")).sendKeys("Portal8*");
		
		 driver.findElement(By.partialLinkText("Create an Account")).click();
	}
}