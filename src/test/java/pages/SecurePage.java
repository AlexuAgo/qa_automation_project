package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecurePage {

    private final WebDriver driver;

    private final By logoutButton = By.cssSelector("a.button.secondary.radius");

    public SecurePage(WebDriver driver) {
        this.driver = driver;
    }

    public void logout() {
        driver.findElement(logoutButton).click();
    }

    public boolean isLogoutButtonDisplayed() {
        return driver.findElement(logoutButton).isDisplayed();
    }
}