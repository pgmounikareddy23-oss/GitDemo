package introduction;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

class Links {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
		//count of links
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		//get count of links in footer section(limiting webdriver scope)  
		WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		//get count of links for first column in footer section
		
		WebElement columndriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(columndriver.findElements(By.tagName("a")).size());
		
		
		//open every link and get title of each link 
		
	  for (int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
		  
	  {
		 String clickLinkOnTab= Keys.chord(Keys.CONTROL,Keys.ENTER);
		 columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickLinkOnTab);
		 Thread.sleep(5000);
	  } 
		 Set<String> abc=driver.getWindowHandles();
		 Iterator<String> it=abc.iterator();
		 
		 while(it.hasNext()) {
			 
			 
			 driver.switchTo().window(it.next());
			 System.out.println(driver.getTitle());
		 }
		 
	  }
	
	}




