package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/" );
		
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//input[@id='checkBoxOption1'])[1]")).click();
		System.out.println(driver.findElement(By.xpath("(//input[@id='checkBoxOption1'])[1]")).isSelected());
		driver.findElement(By.xpath("(//input[@id='checkBoxOption1'])[1]")).click();
//		driver.findElement(By.xpath("//div[@id='checkbox-example']//input[@name='checkBoxOption2']")).click();
//		driver.findElement(By.cssSelector("#checkBoxOption3")).click();
//		 System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());
	}

}
