package nwtt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class headerMenus {
	
	@Test
	
	public void header() throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();   
		
		driver.get("https://www.whitetabletechnology.com/");
		System.out.println("The title of the page" + driver.getTitle());

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
     //.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[3]/a"));    //services
      // driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[4]/a")).
     //training
        
        driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[5]/a")).click();
        
    //    driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[1]/input")).sendKeys("Aditya Testing");
    //    driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[2]/input")).sendKeys("testing@gmail.com");
   //     driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[3]/input")).sendKeys("8979879879");
   //     driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[4]/input")).sendKeys("project"); 
   //     driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[5]/textarea")).sendKeys("collab with project"); 
        
        driver.findElement(By.xpath("/html/body/div[1]/section[2]/div/div[2]/div[2]/div/div/ul/li[2]"));
       // driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[1]/input")).sendKeys("Adii");
        
             //  driver.findElement(By.name("email")).sendKeys("test@gmail.com");
               
             //  driver.findElement(By.name("phone")).sendKeys("8799989450");
        
        
  //  driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[5]/textarea")).sendKeys("I am testing the application");
               
   //     driver.findElement(By.xpath("//*[@id=\"contact-form\"]/div/div[6]/button/span")).click();
        
      //  driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[3]/a"));
      //  driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[3]/a"));
       Thread.sleep(4000);
          
        //driver.close();
	}

}
