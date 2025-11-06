package AmazonList;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnWH {

	public static void main(String[] args) {
	
ChromeDriver driver = new ChromeDriver();
driver.get("https://www.leafground.com/window.xhtml");
//driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//to get the address of the current window

String Parentwindow = driver.getWindowHandle();
System.out.println(Parentwindow);//289BED08CF9A15A5B0EDC2FB9008C61E
 System.out.println(driver.getTitle());
 driver.findElement(By.xpath("//span[text()='Open']")).click();
 //get all the windows
  Set<String>childWindow= driver.getWindowHandles();
  //convert set into list
  List<String> listWindow=new ArrayList<String>(childWindow);
 //navigate to child window 
  driver.switchTo().window(listWindow.get(1));
  //address of child Window
  String chWindow = driver.getWindowHandle();
  System.out.println(chWindow);
  //title of child
  System.out.println(driver.getTitle());
  driver.close();//closes the current tab
  driver.switchTo().window(listWindow.get(1));
  driver.quit();//closes all the windows which is in open
  
  /*for(int i=0;i<listWindow.size();i++) {
	  String Windows = listWindow.get(i);
	  driver.switchTo().window(Windows);
	 // System.out.println(driver.getTitle());*/
  }
	

}
