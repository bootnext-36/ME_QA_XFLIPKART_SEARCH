package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    private final WebDriver driver;
    WebDriverWait wait;
    public Wrappers(WebDriver driver)
    {
        this.driver=driver;
        wait=new WebDriverWait(driver,Duration.ofSeconds(15));

    }
    public void navigateTo(String url)
    {
        driver.get(url);
    }
    public void ElementVisible(WebElement element)
    {
        wait.until(ExpectedConditions.visibilityOf(element));

    }
    public void typeAndEnter(By locator, String text)
    {
        WebElement e1=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        e1.clear();
       e1.sendKeys(text);
       e1.sendKeys(Keys.ENTER);
    }
    public void clickOnLocatedElementElement(By locator)
    {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();;
    }
    
    public List<WebElement>findAllKeywords(By locator)
    {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }
    public List<String> getTexts(By locator) {
    for (int attempt = 0; attempt < 5; attempt++) {
        try {
            List<WebElement> els = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            List<String> out = new ArrayList<>();
            for (WebElement e : els) out.add(e.getText());
            return out;
        } catch (StaleElementReferenceException e) {
            // page redrew while reading, so try again
        }
    }
    throw new RuntimeException("Could not read stable values for " + locator);
}

public List<String> getAttributes(By locator, String attribute) {
    for (int attempt = 0; attempt < 5; attempt++) {
        try {
            List<WebElement> els = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            List<String> out = new ArrayList<>();
            for (WebElement e : els) out.add(e.getAttribute(attribute));
            return out;
        } catch (StaleElementReferenceException e) {
            // try again
        }
    }
    throw new RuntimeException("Could not read stable values for " + locator);
}
}
