package dragndrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class draggy {
	public static void main(String[] args) throws Throwable {
		
		System.setProperty("webdriver.chrome.driver", "./CommonDrivers/chromedriver.exe");
		 // Create a new instance of the ChromeDriver
	    WebDriver driver = new ChromeDriver();

	    // Navigate to the webpage containing the draggable objects
	    driver.get("https://demo.automationtesting.in/Static.html");
	    Thread.sleep(2000);
	    // Locate the source element to be dragged
	    WebElement sourceElement = driver.findElement(By.xpath("//img[@id='angular']"));
	    Thread.sleep(2000);
	    // Locate the target element where the source element will be dropped
	    WebElement targetElement = driver.findElement(By.xpath("//div[@id='droparea']"));
	    Thread.sleep(2000);
	    // Create an instance of Actions
	    Actions actions = new Actions(driver);
	    Thread.sleep(2000);
	    // Perform the drag and drop operation
	    actions.dragAndDrop(sourceElement, targetElement).perform();
	    Thread.sleep(2000);
	    // Close the browser
	    driver.quit();
	}

   
}
