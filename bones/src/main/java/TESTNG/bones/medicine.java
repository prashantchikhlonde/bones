package TESTNG.bones;

	import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

	public class medicine {
	    public static void main(String[] args) throws InterruptedException {
	        // Set driver path
	    	WebDriverManager.chromedriver().setup();	
			WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	    
	            // Test 1: Home Page Title
	            driver.get("https://bonesveinsunani.com/");
	            String title = driver.getTitle();
	            Thread.sleep(4000);

	           /* if(title.contains("Bones Veins Unani")) {
	                System.out.println("Home Page Title Test: PASS");
	            } else {
	                System.out.println("Home Page Title Test: FAIL");
	            }*/

	            // Test 2: Navigation About
	            driver.findElement(By.linkText("About")).click();
	            /*if(driver.getPageSource().contains("Unani Treatment")) {
	                System.out.println("Navigation About Test: PASS");
	            } else {
	                System.out.println("Navigation About Test: FAIL");
	            }*/
	           
	        	Thread.sleep(4000);
	        	// test 2.5:nevigate bones vens
	        	driver.findElement(By.linkText("Bones & Veins")).click();
	        	
	        	//driver.findElement(By.linkText("Common Bones Diseases")).click();
	        	Thread.sleep(4000);
	        	
	        	driver.findElement(By.linkText("Treatment")).click();
	        	Thread.sleep(2000);
	            // Test 3: Contact Form
	            driver.findElement(By.linkText("Contact")).click();
	            WebElement name = driver.findElement(By.name("name"));
	            WebElement email = driver.findElement(By.name("email"));
	            WebElement message = driver.findElement(By.name("message"));
	            WebElement phonenumber = driver.findElement(By.name("number"));
	            Thread.sleep(4000);

	            name.sendKeys("prashant");
	            email.sendKeys("prashant@gmail.com");
	            phonenumber.sendKeys("8080654620");
	            message.sendKeys("hello sir.");
	            js.executeScript("window.scrollBy(0,1000)");
	            Thread.sleep(4000);


	        
	            WebElement sendmessage = driver.findElement(By.id("submit"));
	            sendmessage.click();
	            /*if(driver.getPageSource().contains("Thank you")) {
	                System.out.println("Contact Form Test: PASS");
	            } else {
	                System.out.println("Contact Form Test: FAIL");
	            }*/
	            Thread.sleep(4000);

	     
	            
	     }
	    }
	



