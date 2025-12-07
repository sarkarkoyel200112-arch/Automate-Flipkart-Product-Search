package flipkartProductSearch;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProductSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		
		driver.findElement(By.cssSelector("input[name='q']")).sendKeys("iPhone");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		
		List<WebElement> phoneNames = driver.findElements(By.tagName("a").className("k7wcnx"));
		System.out.println("Number of iPhones: " + phoneNames.size());
		
		for(WebElement ele : phoneNames) {
			System.out.println("Name of iPhones: " + ele.getText());
		}
		
		

	}

}
