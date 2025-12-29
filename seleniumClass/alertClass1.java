package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertClass1 {
public static WebDriver driver;
    public  static void jsClass(WebElement alert)
    {

        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView()",alert);

    }

    public static void main(String[] args) throws InterruptedException {


         driver=new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/alerts");


        WebElement alertButton = driver.findElement(By.id("alertButton"));
        jsClass(alertButton);
        alertButton.click();
        Thread.sleep(1000);
        driver.switchTo().alert().accept();

        WebElement confirmButton = driver.findElement(By.id("confirmButton"));
        confirmButton.click();
        Thread.sleep(1000);
        driver.switchTo().alert().dismiss();

        WebElement promptButton = driver.findElement(By.id("promtButton"));
        promptButton.click();
        Thread.sleep(1000);
        driver.switchTo().alert().sendKeys("saranya");

        Thread.sleep(1000);
        driver.switchTo().alert().accept();




        Thread.sleep(1000);

        driver.quit();

    }

}
