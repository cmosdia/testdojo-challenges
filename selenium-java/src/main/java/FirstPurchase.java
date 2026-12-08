import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

/**
 * First Purchase (Easy) · Flows › E-commerce
 *
 * 1. Start at the shop and add one Wireless Mouse to the cart.
 * 2. Go to checkout. Don't apply a promo code.
 * 3. Fill the shipping details and keep Standard shipping:
 *      Full name  Priya Shah
 *      Email      priya@example.com
 *      Address    221 MG Road
 *      City       Bengaluru
 *      Country    India
 *      PIN code   560001
 *      Phone      9876543210
 * 4. Pay with the approved test card 4242 4242 4242 4242, expiry 12/30, CVV 123.
 * 5. Wait for the order confirmation page and print the order number it shows.
 */
public class FirstPurchase {
    public static void main(String[] args) {
        // ---- TestDojo setup: connects to the browser the checks started. Don't change. ----
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("debuggerAddress", env("TESTDOJO_DEBUGGER", "127.0.0.1:9222"));
        WebDriver driver = new ChromeDriver(options);
        String baseUrl = env("TESTDOJO_URL", "https://testdojo.dev");

        // ---- Your code ----
WebDriverWait wait = new WebDriverWait(
    driver, Duration.ofSeconds(10)
);

// 1. Open shop
driver.get(baseUrl + "/flows/shop.html");

// 2. Add Wireless Mouse to cart
driver.findElement(
    By.xpath("//*[@id='product-grid']/article[2]/div[2]/div[2]/button[1]")
).click();

// 3. Go to checkout
driver.findElement(By.id("checkout-btn")).click();

wait.until(
    ExpectedConditions.elementToBeClickable(By.id("to-shipping"))
).click();

// 4. Fill shipping information
driver.findElement(By.id("ship-name"))
      .sendKeys("Priya Shah");

driver.findElement(By.id("ship-email"))
      .sendKeys("priya@example.com");

driver.findElement(By.id("ship-address"))
      .sendKeys("221 MG Road");

driver.findElement(By.id("ship-city"))
      .sendKeys("Bengaluru");

// 5. Select country
Select country = new Select(
    driver.findElement(By.id("ship-country"))
);

country.selectByVisibleText("India");

// 6. Fill PIN code and phone
driver.findElement(By.id("ship-pin"))
      .sendKeys("560001");

driver.findElement(By.id("ship-phone"))
      .sendKeys("9876543210");

// Keep default Standard shipping
// Do not apply promo code

// 7. Go to payment
driver.findElement(By.id("to-payment")).click();

// 8. Fill payment information
driver.findElement(By.id("card-name"))
      .sendKeys("Priya Shah");

driver.findElement(By.id("card-number"))
      .sendKeys("4242 4242 4242 4242");

driver.findElement(By.id("card-expiry"))
      .sendKeys("12/30");

driver.findElement(By.id("card-cvv"))
      .sendKeys("123");

// 9. Place order
driver.findElement(By.id("place-order")).click();

// 10. Wait for confirmation
wait.until(
    ExpectedConditions.textToBePresentInElementLocated(
        By.id("confirm-title"),
        "Thank you, Priya! Your order is confirmed."
    )
);

// 11. Get dynamic order number
String orderNumber = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.id("order-id")
    )
).getText();

// 12. Print order number
System.out.println("Order number: " + orderNumber);
        // TODO: buy one Wireless Mouse, then print the order number,
        // for example: System.out.println("Order number: " + orderNumber);

        // ---- Done. Don't call driver.quit(): the checks inspect the browser after you finish. ----
        System.exit(0);
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }
}
