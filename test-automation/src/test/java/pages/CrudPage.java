package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CrudPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String baseUrl = "https://test-automation-practice.com.br/crud";

    private final By pageMarker = By.xpath("//*[contains(normalize-space(), 'CRUD Operations')]");
    private final By body = By.tagName("body");

    public CrudPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open() {
        driver.get(baseUrl);
    }

    public boolean isLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageMarker));
        return true;
    }
}
