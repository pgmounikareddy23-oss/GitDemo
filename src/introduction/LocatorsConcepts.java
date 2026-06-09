package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LocatorsConcepts {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
	
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("inputUsername")).sendKeys("mounika");
		//driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
		driver.findElement(By.name("inputPassword")).sendKeys("mounika");
		driver.findElement(By.className("submit")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Mounika");
		//driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("pgmounikareddy23@gmail.com");
		  driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("pgmounikareddy23@gmail.com");
		  //driver.findElement(By.cssSelector("input[placeholder='Phone Number']")).sendKeys("6303585460");
         driver.findElement(By.xpath("//form/input[3]")).sendKeys("6303585460");
         driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
         System.out.println(driver.findElement(By.cssSelector("form p")).getText());
         driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
         driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Mounika");
     	driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
     	//driver.findElement(By.cssSelector(".inputPassword")).sendKeys("rahulshettyacademy");
        // driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
         driver.findElement(By.xpath(".//input[@id='chkboxOne']")).click();
         driver.findElement(By.xpath(".//input[@id='chkboxTwo']")).click();
	//driver.findElement(By.xpath("//button[@class='submit signInBtn']")).click();
	driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
	driver.findElement(By.xpath("//*[text()='Log Out']")).click();
	driver.close();
	}
	
}

