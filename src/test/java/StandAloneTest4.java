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

import sel_pageobjects.CartPage;
import sel_pageobjects.CheckoutPage;
import sel_pageobjects.ConfirmationPage;
import sel_pageobjects.LandingPage;
import sel_pageobjects.ProductCatalogue;

public class StandAloneTest4 {

	public static void main(String[] args) throws InterruptedException {

        String prodName = "ZARA COAT 3";

        System.setProperty("webdriver.chrome.driver",
                "D:\\chrome_downloads\\chromedriver-folder\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        LandingPage landingPage = new LandingPage(driver);
        landingPage.goTo();
        
        ProductCatalogue productCatalogue = landingPage.loginApplication("anshika@gmail.com", "Iamking@000");
//        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProductToCart(prodName); 
        
        CartPage cartPage =  productCatalogue.goToCartPage();
//        CartPage cartPage= new CartPage(driver);
        Boolean match = cartPage.VerifyProductDisplay(prodName);
//    	Assert.assertTrue(match);
    	
    	CheckoutPage checkOutPage  = cartPage.goToCheckout();
    	checkOutPage.selectCountry("india");
    	ConfirmationPage confirmationPage = checkOutPage.submitOrder();
        
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close(); 
        
        
//        driver.get("https://rahulshettyacademy.com/client");
//		driver.findElement(By.id("userEmail")).sendKeys("atik@gmail.com");
//		driver.findElement(By.id("userPassword")).sendKeys("Berman_502");
//		driver.findElement(By.id("login")).click();
		

//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
//
//
//		// Now 'prod' contains the desired WebElement, or it's null if not found
//
//		WebElement prod = products.stream()
//				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(prodName)).findFirst()
//				.orElse(null);
//
//		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//		//popup name = toast-container
//	
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//		//loading name = ng-animating
//		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
//		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
//		
//		List<WebElement> cart = driver.findElements(By.xpath("//*[@class='cartSection']/h3"));
//		
//		Boolean match = cart.stream().anyMatch(cartProd -> cartProd.getText().equalsIgnoreCase(prodN ame));
//		Assert.assertTrue(match);
//		
//		driver.findElement(By.cssSelector(".totalRow button")).click();
//		driver.findElement(By.xpath("//*[@class='input txt']")).sendKeys("123");
//		driver.findElement(By.xpath("(//*[@class='input txt']) [2]")).sendKeys("Mylove Bravo Khochikar");
//		
//		driver.findElement(By.xpath("//*[@name='coupon']")).sendKeys("rahulshettyacademy");
//		
//
//		
//		Actions a= new Actions(driver);
//		a.sendKeys(driver.findElement(By.xpath("//*[@placeholder='Select Country']")), "india").build().perform();
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results ")));
//		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
//		driver.findElement(By.cssSelector(".action__submit")).click();
//		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
//		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
//		driver.close(); , 
    }
}