import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void startDriver() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.manage().window().maximize();
        driver.get("https://moskva.mts.ru/personal");

        By locationPopupButton = By.xpath(
                "//mm-web-button[@type='alternative']//button");

        wait.until(ExpectedConditions.elementToBeClickable(locationPopupButton)).click();
    }

    @AfterEach
    void closeDriver() {
        driver.quit();
    }

    @Test
    void checkBlockTitle() {
        WebElement title = driver.findElement(By.xpath(
                "//*[@id='category-1512579']//*[contains(@class, 'mm-web-categories__title')]"));

        assertTrue(title.isDisplayed());
        assertEquals("Самое нужное", title.getText());
    }

    @Test
    void checkServiceIcons() {
        WebElement widget = driver.findElement(By.xpath("//*[@id='category-1512579']"));
        assertTrue(widget.isDisplayed());

        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                widget
        );

        List<WebElement> icons = driver.findElements(By.xpath(
                "//*[@id='category-1512579']//img[@class='mm-web-image__img']"));

        assertEquals(5, icons.size());

        for (WebElement icon : icons) {
            assertTrue(icon.isDisplayed());
            wait.until(d -> isImageLoaded(icon, jsExecutor));
        }
    }

    private boolean isImageLoaded(WebElement image, JavascriptExecutor jsExecutor) {
        return (boolean) jsExecutor.executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;",
                image
        );
    }

    @Test
    void checkEsimNavigation() {
        WebElement esimCard = driver.findElement(By.xpath(
                "//*[@id='category-1512579']//div[contains(@title, 'Перейти на')]"));

        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                esimCard
        );

        String currentTab = driver.getWindowHandle();

        esimCard.click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        String newTab = "";

        for (String tab : tabs) {
            if (!tab.equals(currentTab)) {
                newTab = tab;
                break;
            }
        }

        driver.switchTo().window(newTab);
        wait.until(ExpectedConditions.urlToBe("https://moskva.mts.ru/personal/sim-to-esim-page"));

        assertEquals("https://moskva.mts.ru/personal/sim-to-esim-page", driver.getCurrentUrl());

        assertEquals("Страница замены Sim на Esim - Москва", driver.getTitle());

        driver.switchTo().window(currentTab);
    }

    @Test
    void checkSearchResults() {
        By searchButtonLocator = By.xpath(
                "//div[contains(@class, 'header-search__btn')]");

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
        searchButton.click();
        WebElement searchField = driver.findElement(By.xpath(
                "//textarea[@id='mm-web-search-modal-header-input']"));
        searchField.sendKeys("Безлимиты");

        By resultsLocator = By.className("mts-search-results-default__item-title");

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(resultsLocator));

        List<WebElement> results = driver.findElements(resultsLocator);

        boolean serviceFound = false;

        for (WebElement result : results) {
            if (result.getText().equals("Безлимит на такси за границей")) {
                serviceFound = true;
                break;
            }
        }

        assertTrue(serviceFound);
    }
}




