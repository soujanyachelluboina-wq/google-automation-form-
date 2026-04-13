package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser() throws InterruptedException
    {
        System.out.println("Browser started...");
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
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        Thread.sleep(3000);
        driver.manage().window().maximize();
        System.out.println("Browser ended");
    }

    @Test
    public void testCase01() throws InterruptedException{

        System.out.println("Test started...");
        Wrappers form =new Wrappers(driver);
        form.enterText(driver.findElement(By.xpath("(//input[@type='text'])[1]")), "Crio Learner");
        Long epochTime= System.currentTimeMillis();
        form.enterText(driver.findElement(By.xpath("//textarea")), "I want to be the best QA Engineer! "+ epochTime);
        form.selectRadioButton(driver.findElements(By.xpath("//*[@role='radiogroup']//div[@class='ulDsOb']")), "6 - 10");
        //List<WebElement> learnedCheckboxes = driver.findElements(By.xpath("//*[@role='checkbox']"));
        String[] values= {"Java", "Selenium", "TestNG"};
        form.selectMultipleCheckboxes(driver.findElements(By.xpath("//*[@role='checkbox']/following-sibling::div")), values);

        driver.findElement(By.xpath("//div[@role='listbox']")).click();
        //Thread.sleep(3000);
        form.selectDropdown(By.xpath("//div[@class='OA0qNb ncFHed QXL7Te']//span[not(contains(text(), 'Choose'))]"), "Mrs");

        form.setCalendarDate(driver.findElement(By.xpath("//input[@type='date']")));
        WebElement hr= driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        WebElement min= driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        form.enterText(hr, "07");
        form.enterText(min, "30");
        WebElement submit= driver.findElement(By.xpath("//div[@aria-label= 'Submit']"));
        form.click(submit);
        Thread.sleep(1000);
        Assert.assertEquals(driver.findElement(By.className("vHW8K")).getText(), "Thanks for your response, Automation Wizard!");
      
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}