package nwtt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class email {
	
@Test
	
	public void emailatheader() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.whitetabletechnology.com/");
	    System.out.println("The title of the page" + driver.getTitle());

  
             
    WebElement mail =  driver.findElement(By.xpath("/html/body/div[1]/header/div[1]/div/div/div[1]/ul/li[1]/a"));
             mail.click();
             

}
}