package nwtt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class dynamicelement {

	
@Test
	
	public void design() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();   
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.whitetabletechnology.com/");
	    System.out.println("The title of the page" + driver.getTitle());
	    //driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[3]/ul/li[1]/ul/li[1]/a")).click();
	 //   driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[3]/ul/li[1]/ul/li[3]/a")).click();
	    
	    driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[3]/ul/li[1]/ul/li[3]/a")).click();
}
}
