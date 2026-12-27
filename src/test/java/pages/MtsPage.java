package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class MtsPage {
    private final String url = "https://moskva.mts.ru/personal";
    private final By locationPopupButton = By.xpath(
            "//mm-web-button[@type='alternative']//button");
    private final By blockTitle = By.xpath(
            "//*[@id='category-1512579']//*[contains(@class, 'mm-web-categories__title')]");
    private final By widget = By.xpath("//*[@id='category-1512579']");
    private final By serviceIcons = By.xpath(
            "//*[@id='category-1512579']//img[@class='mm-web-image__img']");
    private final By esimCard = By.xpath(
            "//*[@id='category-1512579']//a[contains(@href, 'sim-to-esim-page')]");
    private final By searchButton = By.xpath(
            "//div[@class='header-search__btn']");
    private final By searchField = By.xpath(
            "//textarea[@id='mm-web-search-modal-header-input']");
    private final By searchResults = By.className(
            "mts-search-results-default__item-title");
    private final WebDriver driver;
    private final WebDriverWait wait;

    public MtsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openPage() {
        driver.get(url);
    }

    public void closeLocationPopup() {
        wait.until(ExpectedConditions.elementToBeClickable(locationPopupButton)).click();
    }

    public boolean isBlockTitleDisplayed() {
        return driver.findElement(blockTitle).isDisplayed();
    }

    public String getTitle() {
        return driver.findElement(blockTitle).getText();
    }

    public void scrollToWidget() {
        WebElement widgetElement = driver.findElement(widget);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                widgetElement
        );
    }

    public List<WebElement> getServiceIcons() {
        return driver.findElements(serviceIcons);
    }

    public boolean isImageDisplayed(WebElement image) {
        return image.isDisplayed();
    }

    public boolean isImageLoaded(WebElement image) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        return wait.until(d -> (boolean) jsExecutor.executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;",
                image
        ));
    }

    public void scrollToEsimCard() {
        WebElement card = driver.findElement(esimCard);
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                card
        );
    }

    public void clickEsimCard() {
        driver.findElement(esimCard).click();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
    }

    public void waitForEsimPage() {
        wait.until(ExpectedConditions.urlToBe(
                "https://moskva.mts.ru/personal/sim-to-esim-page"));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void clickSearchButton() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void enterSearchText(String text) {
        driver.findElement(searchField).sendKeys(text);
    }

    public List<WebElement> getSearchResults() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(searchResults));
        return driver.findElements(searchResults);
    }
}
