package nwtt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class socialmedia {
@Test
	
	public void linkedin() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.whitetabletechnology.com/");
	    System.out.println("The title of the page" + driver.getTitle());

        //WebElement lin =  driver.findElement(By.xpath("/html/body/div[1]/header/div[1]/div/div/div[2]/ul/li[1]/a[2]"));
        //     lin.click();
             
             WebElement lin =  driver.findElement(By.xpath("/html/body/div[1]/header/div[1]/div/div/div[2]/ul/li[2]/a"));
             lin.click();
             
}

}
