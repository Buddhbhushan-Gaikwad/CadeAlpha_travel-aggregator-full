package TravelAgent.TravelAggregator.service;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SeleniumHelper {

    public static boolean wasCalled = false;

    public static void openWebsiteAndSearch(String url, String from, String to, String date) {
        wasCalled = true;

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--start-maximized");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Actions actions = new Actions(driver);

        try {
            driver.get(url);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // ✅ Close popup if appears
            try {
                WebElement popupClose = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(@class,'commonModal__close')]")));
                popupClose.click();
            } catch (TimeoutException ignored) {}

            // ✅ From city
            WebElement fromInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for=\"fromCity\"]")));
            fromInput.click();
            WebElement fromTextBox = driver.findElement(By.xpath("//input[@placeholder='From']"));
            fromTextBox.sendKeys(from);
            Thread.sleep(1000);
            actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();

            try {
                Actions act = new Actions(driver);
                act.moveByOffset(10, 10).click().perform(); // random click outside calendar Thread.sleep(500);
            } catch (Exception ignored) {}

            // ✅ To city
            WebElement toInput = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@for=\"toCity\"]")));
            toInput.click();

            WebElement toInputBox = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input.react-autosuggest__input[placeholder='To']")));
            toInputBox.click();
            toInputBox.clear();
            toInputBox.sendKeys(to);
            Thread.sleep(1000);
            actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();

            try {
                    Actions act = new Actions(driver);
                    act.moveByOffset(10, 10).click().perform(); // random click outside calendar Thread.sleep(500);
                 } catch (Exception ignored) {}

            System.out.println("🗓 Selected Date Argument: " + date);

            // ✅ Handle Travel Date
//            try {
//                WebElement dateInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("travelDate")));
//
//                JavascriptExecutor js = (JavascriptExecutor) driver;
//                // Remove readonly
//                js.executeScript("arguments[0].removeAttribute('readonly');", dateInput);
//                // Set new date value
//                js.executeScript("arguments[0].value = arguments[1];", dateInput, date);
//                System.out.println("✅ Travel date set to: " + date);
//
//                try {
//                    Actions act = new Actions(driver);
//                    act.moveByOffset(10, 10).click().perform(); // random click outside calendar Thread.sleep(500);
//                } catch (Exception ignored) {}
//
//                // Hide calendar overlays if open
//                js.executeScript("document.querySelectorAll('.DayPicker, .overlay, .modal').forEach(e => e.style.display='none');");
//                Thread.sleep(700);
//
//            } catch (Exception e) {
//                System.out.println("⚠️ Could not set travel date: " + e.getMessage());
//            }

            // ✅ Click “Search” button (JS click to avoid overlay)
            try {
                WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector(".primaryBtn.font24.latoBold.widgetSearchBtn")));

                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView({block: 'center'});", searchBtn);
                Thread.sleep(500);
                js.executeScript("arguments[0].click();", searchBtn);

                System.out.println("✅ Search button clicked successfully!");

            } catch (Exception e) {
                System.out.println("❌ Search button click failed: " + e.getMessage());
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Optional: close browser
            // driver.quit();
        }
    }
}
