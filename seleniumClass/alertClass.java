package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertClass {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver=new ChromeDriver();

        driver.manage().window().maximize();;

        driver.get("https://www.selenium.dev/selenium/web/alerts.html");
        Thread.sleep(1000);


        WebElement alert = driver.findElement(By.id("alert"));
        alert.click();
        Thread.sleep(1000);
        driver.switchTo().alert().accept();

        WebElement prompt = driver.findElement(By.id("prompt"));
        prompt.click();
        Thread.sleep(1000);
        driver.switchTo().alert().sendKeys("Axess Technology");
        Thread.sleep(1000);
        driver.switchTo().alert().accept();

        WebElement confirm = driver.findElement(By.id("confirm"));
        confirm.click();
        Thread.sleep(1000);
        driver.switchTo().alert().dismiss();



        Thread.sleep(1000);

        driver.quit();


    }

}
