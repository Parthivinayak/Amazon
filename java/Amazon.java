import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Amazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions chromeoptions=new ChromeOptions();
		chromeoptions.addArguments("Guest");
		ChromeDriver driver = new ChromeDriver(chromeoptions);
		driver.get("https://www.amazon.in/");
		try {
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@class='a-button-text']")).click();
		driver.findElement(By.xpath("//input[@class='nav-progressive-attribute'][1]")).sendKeys("Phones");
		driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		//explicit wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		List<WebElement> allPhones = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//span[@class='a-price-whole']")));
		System.out.println(allPhones.size());
		List<String> list = new ArrayList<String>();
		for(WebElement eachElement : allPhones )
		{
			String text = eachElement.getText();
			list.add(text);
			
		}
		System.out.println(list);
		}catch(Exception e) {
			
		}finally {
			driver.quit();
		}
	}

}
