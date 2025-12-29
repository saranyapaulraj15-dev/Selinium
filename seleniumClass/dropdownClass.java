package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class dropdownClass {

    public static WebDriver driver;

    public static void jsScroll(WebElement alert) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", alert);
    }

    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://practice.expandtesting.com/dropdown");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        WebElement dropdown = driver.findElement(By.id("dropdown"));
        jsScroll(dropdown);
        Select select = new Select(dropdown);

//        select.selectByIndex(2);
//        select.selectByValue("1");
        select.selectByVisibleText("Option 1");
//        select.selectByContainsVisibleText("tion 1");

        WebElement dropdown1 = driver.findElement(By.id("elementsPerPageSelect"));
        Select select1=new Select(dropdown1);
        select1.selectByValue("50");



        WebElement dropdown2 = driver.findElement(By.id("country"));
        Select select2=new Select(dropdown2);
        select2.selectByValue("IN");
        Thread.sleep(1000);

        select2.selectByIndex(4);
        Thread.sleep(1000);

        select2.selectByVisibleText("Jamaica");
        Thread.sleep(1000);

        select2.selectByContainsVisibleText("Jer");




        Thread.sleep(3000);

        driver.quit();


    }
}
