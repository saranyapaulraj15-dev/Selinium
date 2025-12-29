package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class dropdownClass1 {

    public static WebDriver driver;

    public static void jsScroll(WebElement alert) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView()", alert);
    }

    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        WebElement name = driver.findElement(By.id("name"));
      //  jsScroll(name);
        name.sendKeys("Saranya");
        Thread.sleep(1000);
        driver.findElement(By.id("email")).sendKeys("saranyapaulraj15@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.id("phone")).sendKeys("9025997950");
        Thread.sleep(1000);
        driver.findElement(By.id("textarea")).sendKeys("Madipakkam");
        Thread.sleep(1000);
        driver.findElement(By.id("female")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("wednesday")).click();
        Thread.sleep(1000);

        WebElement country = driver.findElement(By.id("country"));
        jsScroll(country);
        Select select = new Select(country);
        select.selectByValue("india");
        Thread.sleep(1000);

        WebElement colors = driver.findElement(By.id("colors"));
        Select select1 = new Select(colors);
        select1.selectByVisibleText("Red");
        Thread.sleep(1000);

        WebElement animals = driver.findElement(By.id("animals"));
        Select select2 = new Select(animals);
        select2.selectByContainsVisibleText("Gir");
        Thread.sleep(1000);
//

        WebElement alertButton = driver.findElement(By.xpath("//button[text()='Simple Alert']"));
        jsScroll(alertButton);
        alertButton.click();
        Thread.sleep(100);
        driver.switchTo().alert().accept();

        WebElement confirmButton = driver.findElement(By.id("confirmBtn"));
        confirmButton.click();
        Thread.sleep(1000);
        driver.switchTo().alert().dismiss();

        WebElement promptbox = driver.findElement(By.id("promptBtn"));
        promptbox.click();
        Thread.sleep(1000);
        driver.switchTo().alert().sendKeys("Saranya");
        Thread.sleep(3000);
        driver.switchTo().alert().accept();

        Thread.sleep(1000);
        WebElement element = driver.findElement(By.xpath("//div[@class='dropdown']"));
        jsScroll(element);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
        Thread.sleep(1000);

        Actions actions1 = new Actions(driver);
        WebElement draggable = driver.findElement(By.id("draggable"));
       // jsScroll(draggable);
        WebElement droppable = driver.findElement(By.id("droppable"));
        Thread.sleep(500);
        actions1.dragAndDrop(draggable, droppable).perform();
        Thread.sleep(500);

        WebElement table = driver.findElement(By.xpath("//h2[text()='Static Web Table']"));
        jsScroll(table);
        WebElement bookTable = driver.findElement(By.name("BookTable"));

        WebElement trow = driver.findElement(By.tagName("tr"));
        System.out.println(trow.getText());




        Thread.sleep(3000);
        driver.quit();
    }


}
