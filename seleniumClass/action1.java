package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class action1 {

    public static void main(String[] args) throws InterruptedException {

       WebDriver driver=new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.flipkart.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        Actions actions=new Actions(driver);

        List<WebElement> menu = driver.findElements(By.xpath("//div[@class='_1ch8e_']"));



        for (WebElement w : menu)
        {
            Thread.sleep(300);

            actions.moveToElement(w).perform();

        }



        Thread.sleep(3000);

        driver.quit();



    }
}
