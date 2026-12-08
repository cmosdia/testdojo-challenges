import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Registration Rookie (Easy) · Elements › Forms
 *
 * 1. Fill the registration form:
 *      Full name      Asha Verma
 *      Email          asha.verma@example.com
 *      Phone          9876543210
 *      Date of birth  21 April 1998
 *      Password       any, at least 6 characters, confirmed
 * 2. Submit the form and wait for the success message.
 * 3. In the Autosuggest field, type "Ind" and choose "India" from the suggestions.
 */
public class RegistrationRookie {
    public static void main(String[] args) {
        // ---- TestDojo setup: connects to the browser the checks started. Don't change. ----
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("debuggerAddress", env("TESTDOJO_DEBUGGER", "127.0.0.1:9222"));
        WebDriver driver = new ChromeDriver(options);
        String baseUrl = env("TESTDOJO_URL", "https://testdojo.dev");

        // ---- Your code ----
      driver.get(baseUrl + "/elements/forms.html");

driver.get(baseUrl + "/elements/forms.html");

WebDriverWait wait = new WebDriverWait(
    driver, Duration.ofSeconds(10)
);

// Fill registration form
driver.findElement(By.id("form-name"))
      .sendKeys("Asha Verma");

driver.findElement(By.id("form-email"))
      .sendKeys("asha.verma@example.com");

driver.findElement(By.id("form-password"))
      .sendKeys("Test123@");

driver.findElement(By.id("form-confirm-password"))
      .sendKeys("Test123@");

driver.findElement(By.id("form-phone"))
      .sendKeys("9876543210");

// Date of birth: 21 April 1998
driver.findElement(By.id("form-dob"))
      .sendKeys("04211998");

// Submit
driver.findElement(By.id("form-submit-btn")).click();

// Wait for success message
wait.until(
    ExpectedConditions.textToBePresentInElementLocated(
        By.id("form-summary"),
        "Account created successfully!"
    )
);

// Autosuggest
driver.findElement(By.id("form-autosuggest"))
      .sendKeys("Ind");

// Select India
wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("//*[normalize-space(text())='India']")
    )
).click();

        // TODO: fill the form, submit it, then pick India from the autosuggest.

        // ---- Done. Don't call driver.quit(): the checks inspect the browser after you finish. ----
        System.exit(0);
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }
}
