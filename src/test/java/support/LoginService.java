package support;



import java.time.Duration;
 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
 
/**
* Simplest login helper for https://the-internet.herokuapp.com/login
*/
@Test
public class LoginService {
 
    private static final String URL = "https://the-internet.herokuapp.com/login";
 
    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BTN = By.cssSelector("button[type='submit']");
    private static final By FLASH = By.id("flash");
 
    /**
     * Perform login and return a simple result object.
     */
    public static Result doLogin(WebDriver driver, String user, String pass) {
        driver.get(URL);
 
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
 
        WebElement u = wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME));
        u.clear();
        u.sendKeys(user == null ? "" : user);
 
        WebElement p = driver.findElement(PASSWORD);
        p.clear();
        p.sendKeys(pass == null ? "" : pass);
 
        driver.findElement(LOGIN_BTN).click();
 
        WebElement flash = wait.until(ExpectedConditions.visibilityOfElementLocated(FLASH));
        String raw = flash.getText().replace("×", "").trim();
 
        String status = raw.toLowerCase().contains("you logged into a secure area!")
                ? "SUCCESS"
                : "FAIL";
 
        return new Result(status, raw);
    }
 
    public static class Result {
        public final String status;
        public final String message;
 
        public Result(String status, String message) {
            this.status = status;
            this.message = message;
        }
    }
}
 