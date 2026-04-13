package demo.wrappers;
import java.util.*;
import java.util.List;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

//import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public void enterText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
        
    }

    // ✅ Radio Button Selection
    public void selectRadioButton(List<WebElement> elements, String value) {
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
        for (WebElement elem : elements) {
            if (elem.getText().equalsIgnoreCase(value)) {
                elem.click();
                break;
            }
        }

}

    // ✅ Multiple Checkbox Selection (Google Forms safe)
    public void selectMultipleCheckboxes(List<WebElement> elements, String[] values) {
        //wait.until(ExpectedConditions.visibilityOfAllElements(elements));
        for (String value : values) {
            for (WebElement elem : elements) {
               
                if (elem.getText().contains(value)){

                        
                        elem.click();
                    break;
                }
            }
        }
    
    }
    public void selectDropdown(By locator, String value) {
        List<WebElement> elements = wait.until(
        ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
    );
        for (WebElement elem : elements) {
            if (elem.getText().equals(value)) {
                elem.click();
                break;
            }
        }
    
    }
    public void setCalendarDate(WebElement element){
        LocalDate date = LocalDate.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = date.format(formatter);
        enterText(element, formattedDate);
    }

}

