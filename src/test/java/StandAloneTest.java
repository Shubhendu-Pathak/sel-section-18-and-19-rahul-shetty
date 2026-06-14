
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

public class StandAloneTest {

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
		WebElement prod = products.stream()
		        .filter(product -> product.findElement(By.tagName("b"))
		        .getText().equals(prodName))
		        .findFirst()
		        .orElse(null);
		System.out.println(prod);
		if (prod != null) {
		    prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		}
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<WebElement> cart = driver.findElements(By.xpath("//*[@class='cartSection']/h3"));
		Boolean match = cart.stream().anyMatch(cartProd -> cartProd.getText().equalsIgnoreCase(prodName));
//		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.xpath("//*[@class='input txt']")).sendKeys("123");
		driver.findElement(By.xpath("(//*[@class='input txt']) [2]")).sendKeys("Mylove Bravo Khochikar");
		driver.findElement(By.xpath("//*[@name='coupon']")).sendKeys("rahulshettyacademy");
		
		Actions a= new Actions(driver);
		a.sendKeys(driver.findElement(By.xpath("//*[@placeholder='Select Country']")), "india").build().perform();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
		// regex xpath (//button[contains(@class,'ta-item')])[2]
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
		
		 
	}

}
