package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
        driver.get("https://amazon.com/");
        Actions ac=new Actions(driver);
        WebElement move=driver.findElement(By.cssSelector("#nav-link-accountList"));
        ac.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello");
        
        ac.moveToElement(move).contextClick().build().perform();	
        //move to specific element
        //ac.moveToElement(move).build().perform();
	}

}
