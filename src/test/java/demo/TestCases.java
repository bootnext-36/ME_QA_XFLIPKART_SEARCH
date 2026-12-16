package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.openqa.selenium.TimeoutException;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapper;
    @Test
   
public void testCase01() {
    System.out.println("Test case01 is started");
    int count = 0;

    wrapper.navigateTo("https://www.flipkart.com/");
    wrapper.typeAndEnter(By.xpath("//input[@name='q']"), "Washing Machine");

    wrapper.clickOnLocatedElementElement(By.xpath("//div[contains(text(),'Popularity')]"));

    List<WebElement> findRating = wrapper.findAllKeywords(By.xpath("//div[@class='MKiFS6']"));
    System.out.println("Ratings found: " + findRating.size());

    for (WebElement rating : findRating) {
        String text = rating.getText().trim();
        if (text.isEmpty()) continue;
        try {
            if (Double.parseDouble(text) <= 4) {
                count++;
            }
        } catch (NumberFormatException e) {
            System.out.println("Skipping non-numeric rating: " + text);
        }
    }
    System.out.println("Items with rating 4 stars or less: " + count);
}

@Test

public void testCase02() throws InterruptedException
{

    System.out.println("Tets case02 is started");
    int match=0;
    wrapper.navigateTo("https://www.flipkart.com/");
    Thread.sleep(2000);

        wrapper.typeAndEnter(By.xpath("//input[@name='q']"), "iPhone");
    List<WebElement>findDiscountElement=wrapper.findAllKeywords(By.xpath("//div[@class='HQe8jr']"));
    List<WebElement>findTheTiltle=wrapper.findAllKeywords(By.xpath("//div[@class='RG5Slk']"));

    for(int i=0;i<findDiscountElement.size();i++)
    {
        String findDiscount=findDiscountElement.get(i).getText();
        String findTitle=findTheTiltle.get(i).getText();
        String digit=findDiscount.replaceAll("[^0-9]","");
        if(digit.isEmpty()) continue;
        if(Integer.parseInt(digit)>17)
        {
            System.out.println("Title with who's discount si greater than 17%: "+findTitle + " "+digit);
            match++;
        }
    }

    if(match==0)
    {
        System.out.println("Item not found grater than 17% discount: "+match);
    }

else{
    System.out.println("Match found for the 17% discount: ");
}
}


@Test
public void testCase03()
{
    System.out.println("Test case03 is started");
    wrapper.navigateTo("https://www.flipkart.com/");
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    wrapper.typeAndEnter(By.xpath("//input[@name='q']"), "Coffee Mug");
    JavascriptExecutor js = (JavascriptExecutor) driver;

    // wait for the search results to show
    wrapper.findAllKeywords(By.xpath("//a[@class='pIpigb']"));

  WebElement selectRating = wait.until(ExpectedConditions.presenceOfElementLocated(
    By.xpath("//div[contains(text(), '4★ & above')]")));
    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", selectRating);


    // click it, then wait for the URL to change
    String oldUrl = driver.getCurrentUrl();
    wait.until(ExpectedConditions.elementToBeClickable(selectRating)).click();
    try {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldUrl)));
    } catch (TimeoutException e) {
        System.out.println("URL did not change after clicking the filter");
    }
    System.out.println("URL after filter: " + driver.getCurrentUrl());

    // read the results
    List<WebElement> reviews = wrapper.findAllKeywords(By.xpath("//span[@class='PvbNMB']"));
    List<WebElement> names = wrapper.findAllKeywords(By.xpath("//a[@class='pIpigb']"));
    List<WebElement> images = wrapper.findAllKeywords(By.xpath("//img[@class='UCc1lI']"));
    int n = Math.min(reviews.size(), Math.min(names.size(), images.size()));
    System.out.println("Reviews: " + reviews.size() + ", names: " + names.size() + ", images: " + images.size());

    List<String> reviewTexts = wrapper.getTexts(By.xpath("//span[@class='PvbNMB']"));
    List<String> nameTexts = wrapper.getTexts(By.xpath("//a[@class='pIpigb']"));
    List<String> imageUrls = wrapper.getAttributes(By.xpath("//img[@class='UCc1lI']"), "src");

System.out.println("Reviews: " + reviewTexts.size() + ", names: " + nameTexts.size() + ", images: " + imageUrls.size());

List<Integer> count = new ArrayList<>();
List<String> mugNames = new ArrayList<>();
List<String> imagesUrl = new ArrayList<>();
for (int i = 0; i < n; i++)
{
    String findCounts = reviewTexts.get(i).replaceAll("[^0-9]", "");
    if (findCounts.isEmpty()) continue;
    count.add(Integer.parseInt(findCounts));
    mugNames.add(nameTexts.get(i));
    imagesUrl.add(imageUrls.get(i));
}

    // sort the positions by review count, highest first
    List<Integer> order = new ArrayList<>();
    for (int i = 0; i < count.size(); i++)
        order.add(i);
    order.sort((a, b) -> Integer.compare(count.get(b), count.get(a)));

    // print the top five
    System.out.println("Top five mugs by number of reviews");
    for (int r = 0; r < Math.min(5, order.size()); r++)
    {
        int i = order.get(r);
        System.out.println((r + 1) + ") " + mugNames.get(i) + " | Reviews: " + count.get(i) + " | Image: " + imagesUrl.get(i));
    }
}
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);
        wrapper =new Wrappers(driver); 
        driver.manage().window().maximize();

    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}