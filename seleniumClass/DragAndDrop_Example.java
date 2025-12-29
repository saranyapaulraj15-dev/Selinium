package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragAndDrop_Example
{

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver=new ChromeDriver();

       driver.manage().window().maximize();

        driver.get("https://demo.automationtesting.in/Static.html");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));





        Actions actions=new Actions(driver);
        WebElement angular = driver.findElement(By.id("angular"));
        WebElement drop = driver.findElement(By.id("droparea"));
        actions.dragAndDrop(angular,drop).perform();
        Thread.sleep(1000);

        WebElement mongo = driver.findElement(By.id("mongo"));
        WebElement drop1 = driver.findElement(By.id("droparea"));
        actions.dragAndDrop(mongo,drop1).perform();
        Thread.sleep(1000);

        WebElement node = driver.findElement(By.id("node"));
        WebElement drop2 = driver.findElement(By.id("droparea"));
        actions.dragAndDrop(node,drop2).perform();



        Thread.sleep(3000);

        driver.quit();




    }








}
