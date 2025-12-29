package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Action_Class {

    public static void main(String[] args) throws InterruptedException {

       ChromeDriver driver=new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.firstcry.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

          Actions action=new Actions(driver);

        List<WebElement> menu = driver.findElements(By.xpath("//li[@class='M14_42 categry']//a"));

        List<String> items=new ArrayList<>();

//        for (WebElement m:menu)
//        {
//
//            items.add(m.getText());
//
//            Thread.sleep(1000);
//
//            action.moveToElement(m).perform();
//
//        }

        System.out.println(items);

        String[] it={" All Categories" ," BOY FASHION"," GIRL FASHION"," Footwear"," Toys"," Diapering"," Gear"," Feeding"," Bath"," Nursery"," Moms"," Health"," Boutiques" };

        for (int i=1;i<it.length;i++)
        {
         Thread.sleep(100);

            WebElement item = driver.findElement(By.xpath("//a[text()='" + it[i] + "']"));

            action.moveToElement(item).perform();

        }

        Thread.sleep(1000);

        WebElement product = driver.findElement(By.xpath("(//a[@title='VIEW ALL PREMIUM PRODUCTS'])[2]"));
        action.moveToElement(product).click().perform();
        Thread.sleep(1000);

        WebElement cloth = driver.findElement(By.xpath("//span[text()='Clothes & Shoes']"));
        action.doubleClick(cloth).click().perform();

        action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
        Thread.sleep(1000);

        WebElement searchBox = driver.findElement(By.id("search_box"));
        searchBox.click();
        Thread.sleep(1000);

        action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();



        Thread.sleep(5000);

        driver.quit();

    }


}
