
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
    String prodName = "ZARA COAT 3";	
		
	System.setProperty("webdriver.chrome.driver",
                "D:\\chrome_downloads\\chromedriver-folder\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://rahulshettyacademy.com/client");
	
	driver.findElement(By.id("userEmail")).sendKeys("atik@gmail.com");
	driver.findElement(By.id("userPassword")).sendKeys("Berman_502");
	driver.findElement(By.id("login")).click();
		 
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
	System.out.println(products);
	WebElement prod = products.stream().filter(a -> a.findElement(By.tagName("b")))
	
	}

}
