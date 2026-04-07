package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativexpath {
public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com");
		
		WebElement userName = driver.findElement(By.xpath("//*[@id=\"email\"]"));
		userName.sendKeys("nitinmore");
		
		WebElement passWord = driver.findElement(By.xpath("//*[@id=\"pass\"]"));
		passWord.sendKeys("2222");
}
}