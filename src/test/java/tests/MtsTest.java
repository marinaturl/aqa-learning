package tests;

import driver.Driver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import pages.MtsPage;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {
    Driver driver = new Driver();
    MtsPage mtsPage;

    @BeforeEach
    void start() {
        driver.startDriver();
        mtsPage = new MtsPage(driver.getDriver(), driver.getWait());
        mtsPage.openPage();
        mtsPage.closeLocationPopup();
    }

    @AfterEach
    void closeDriver() {
        driver.quitDriver();
    }

    @Test
    void checkBlockTitle() {
        assertTrue(mtsPage.isBlockTitleDisplayed());
        assertEquals("Самое нужное", mtsPage.getTitle());
    }

    @Test
    void checkServiceIcons() {
        mtsPage.scrollToWidget();
        List<WebElement> icons = mtsPage.getServiceIcons();
        assertEquals(5, icons.size());
        for (WebElement icon : icons) {
            assertTrue(mtsPage.isImageDisplayed(icon));
            assertTrue(mtsPage.isImageLoaded(icon));
        }
    }

    @Test
    void checkEsimNavigation() {
        mtsPage.scrollToEsimCard();
        String currentTab = driver.getDriver().getWindowHandle();
        mtsPage.clickEsimCard();
        List<String> tabs = new ArrayList<>(driver.getDriver().getWindowHandles());
        for (String tab : tabs) {
            if (!tab.equals(currentTab)) {
                driver.getDriver().switchTo().window(tab);
                break;
            }
        }

        mtsPage.waitForEsimPage();

        assertEquals("https://moskva.mts.ru/personal/sim-to-esim-page", mtsPage.getCurrentUrl());
        assertEquals("Страница замены Sim на Esim - Москва", mtsPage.getPageTitle());

        driver.getDriver().switchTo().window(currentTab);
    }

    @Test
    void checkSearchResults() {
        mtsPage.clickSearchButton();
        mtsPage.enterSearchText("Безлимиты");
        List<WebElement> results = mtsPage.getSearchResults();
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



