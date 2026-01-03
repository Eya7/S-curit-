// Make sure this is at the top of your file with NO package declaration
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GhostBot {
    public static void main(String[] args) {
        System.out.println("👻 GhostBot starting...");
        
        // ChromeDriver 119+ works with Selenium 4.11+
        // No need to set property for Selenium 4.6+
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.get("http://localhost:3000");
            Thread.sleep(2000);
            
            // Login
            driver.findElement(By.xpath("//input[@placeholder='Username']"))
                  .sendKeys("aya");
            driver.findElement(By.xpath("//input[@placeholder='Password']"))
                  .sendKeys("Aya123");
            driver.findElement(By.xpath("//button[text()='Login']")).click();
            Thread.sleep(2000);
            
            // Send message
            driver.findElement(By.xpath("//input[@placeholder='Message']"))
                  .sendKeys("Hello from GhostBot");
            driver.findElement(By.xpath("//button[text()='Send Message']")).click();
            Thread.sleep(2000);
            
            System.out.println("✅ Message sent!");
            
            // Logout
            driver.findElement(By.xpath("//button[text()='Logout']")).click();
            Thread.sleep(2000);
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
            System.out.println("👻 GhostBot finished");
        }
    }
}