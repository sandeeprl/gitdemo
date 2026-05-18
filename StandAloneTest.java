package rahulshettyacademy.tests;

import static org.testng.Assert.assertTrue;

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

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromiumdriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		
		String productname="ZARA COAT 3";
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("sandeep2@testmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Sandeep2@testmail.com");
		driver.findElement(By.id("login")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));// wait for products to load
		List<WebElement> products =driver.findElements(By.cssSelector(".mb-3"));
		
		//when we needwebelement use filter
		WebElement productelement =products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		
		productelement.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		//
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		//click on cart
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']")));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();//custom css
		
		//view cart page
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));//css
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='cartSection']//h3")));
		
		List <WebElement> cartproducts= driver.findElements(By.cssSelector(".cartSection h3"));
		
		//when we need only condition to match then use anymatch
		Boolean match = cartproducts.stream().anyMatch(cartproduct ->cartproduct.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);
		
		//click checkout
		
		driver.findElement(By.cssSelector(".totalRow button")).click(); //traverse from parent using .classname tagname
		
		
		//payment page
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();   //cssselector [attribute='value']
		
		// wait untill result
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));//css
		
		driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		//thank page
		//String confirmmessage= driver.findElement(By.cssSelector(".hero-primary")).getText();
		//Assert.assertTrue(false, confirmmessage)
	

	}

}
