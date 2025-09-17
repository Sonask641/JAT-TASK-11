package Task11;


		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;

		import java.util.Set;

		public class WindowHandling {
		    public static void main(String[] args) throws InterruptedException {
		        
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();

		       
		        driver.get("https://the-internet.herokuapp.com/windows");

		        // Click "Click Here" link
		        WebElement clickHere = driver.findElement(By.linkText("Click Here"));
		        clickHere.click();

		        // Store main window handle
		        String mainWindow = driver.getWindowHandle();

		        // Get all windows
		        Set<String> allWindows = driver.getWindowHandles();

		        for (String window : allWindows) {
		            if (!window.equals(mainWindow)) {
		                // Switch to new window
		                driver.switchTo().window(window);

		                // Verify text
		                String text = driver.findElement(By.tagName("h3")).getText();
		                if (text.equals("New Window")) {
		                    System.out.println("Verified: New window text is correct.");
		                }

		                // Close new window
		                driver.close();
		            }
		        }

		        // Switch back to main window
		        driver.switchTo().window(mainWindow);
		        System.out.println("Back to original window.");

		        // Close browser
		        driver.quit();
		    }
		

	}


