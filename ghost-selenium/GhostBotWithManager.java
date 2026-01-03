import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GhostBotWithManager {
    
    public static void main(String[] args) {
        System.out.println("👻 GhostBot with WebDriverManager");
        
        // Automatically downloads and sets up ChromeDriver
        WebDriverManager.chromedriver().setup();
        
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.get("http://localhost:3000");
            // ... rest of your code
        } finally {
            driver.quit();
        }
    }
}