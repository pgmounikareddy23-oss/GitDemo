package introduction;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;
public class SelfIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //System.setProperty("webdriver.chrome.driver","C:\\Users\\Pgskr\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		 //geckodriver.exe
		// WebDriverManager.firefoxdriver().setup();
		//WebDriver driver=new FirefoxDriver();
		
		driver.get("https://rahulshettyacademy.com/");
	    System.out.println(driver.getTitle());
	    System.out.println(driver.getCurrentUrl());
	    //driver.quit();
	    driver.close();
	}

}
