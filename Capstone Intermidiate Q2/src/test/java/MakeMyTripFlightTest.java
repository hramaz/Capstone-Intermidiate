import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.concurrent.TimeUnit;

public class MakeMyTripFlightTest {

    public static void main(String[] args) {

        // STEP 1: Setup ChromeDriver manually
        System.setProperty("webdriver.chrome.driver", "E:\\Capstone Intermidiate Q2\\src\\test\\Resources\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        // STEP 2: Browser settings
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        // STEP 3: Launch MakeMyTrip
        driver.get("https://www.makemytrip.com/");

        WebDriverWait wait = new WebDriverWait(driver, 15); // Selenium 3.x style

        // STEP 4: Handle login popup
        driver.findElement(By.tagName("body")).click();

        // STEP 5: Click Flights
        driver.findElement(By.xpath("//span[text()='Flights']")).click();

        // STEP 6: Select ROUND TRIP
        driver.findElement(By.xpath("//li[@data-cy='roundTrip']")).click();

        // STEP 7: Enter FROM location
        WebElement from = driver.findElement(By.id("fromCity"));
        from.click();
        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("HYD");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Hyderabad')]"))).click();

        // STEP 8: Enter TO location
        WebElement to = driver.findElement(By.id("toCity"));
        to.click();
        driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("MAA");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Chennai')]"))).click();

        // STEP 9: Select Departure Date
        driver.findElement(By.xpath("//div[@aria-label='Wed Mar 20 2024']")).click();

        // STEP 10: Select Return Date
        driver.findElement(By.xpath("//div[@aria-label='Wed Mar 27 2024']")).click();

        // STEP 11: Click Search
        driver.findElement(By.xpath("//a[text()='Search']")).click();

        // STEP 12: Verification
        wait.until(ExpectedConditions.titleContains("Flights"));
        System.out.println("✅ Search Results Page displayed successfully");

        // STEP 13: Close browser
        // driver.quit();
    }
}
