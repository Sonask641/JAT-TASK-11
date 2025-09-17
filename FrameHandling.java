package Task11;



	import java.time.Duration;

import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class FrameHandling {
	    public static void main(String[] args) {
	        // Launch browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Navigate to URL
	        driver.get("http://the-internet.herokuapp.com/nested_frames");
	        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        
	        // Switch to top frame
	        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-top']")));

	        // Switch to left frame
	        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-left']")));
	        System.out.println("Left Frame Text: " + driver.findElement(By.tagName("body")).getText());

	        // Back to top frame
	        driver.switchTo().parentFrame();

	        // Switch to middle frame
	        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-middle']")));
	        System.out.println("Middle Frame Text: " + driver.findElement(By.id("content")).getText());

	        // Back to top frame
	        driver.switchTo().parentFrame();

	        // Switch to right frame
	        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-right']")));
	        System.out.println("Right Frame Text: " + driver.findElement(By.tagName("body")).getText());

	        // Back to main content
	        driver.switchTo().defaultContent();

	        // Switch to bottom frame
	        driver.switchTo().frame(driver.findElement(By.cssSelector("frame[name='frame-bottom']")));
	        System.out.println("Bottom Frame Text: " + driver.findElement(By.tagName("body")).getText());

	        // Close browser
	        driver.quit();
	    }
	

	}


