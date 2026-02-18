package BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class BaseClass {




   public static WebDriver driverObj;
 
   public void setup() {
       WebDriverManager.chromedriver().setup();
       driverObj = new ChromeDriver();
       driverObj.manage().window().maximize();
       driverObj.get("https://wordpress.org/");
   }

   public void closeDown() {
       driverObj.quit();
   }
}