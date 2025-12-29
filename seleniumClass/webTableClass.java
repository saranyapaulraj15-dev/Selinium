package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class webTableClass {

    public static WebDriver driver;
    public  static void jsScroll(WebElement alert)
    {

        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView()",alert);

    }
    public static void main(String[] args) throws InterruptedException {

        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        WebElement table = driver.findElement(By.xpath("//h2[text()='Static Web Table']"));
        jsScroll(table);


        WebElement bookTable = driver.findElement(By.xpath("//table[@name='BookTable']"));

//        WebElement trow = driver.findElement(By.tagName("tr"));
//        System.out.println(trow.getText());
//        System.out.println(bookTable.getText());

//        WebElement trow1 = driver.findElement(By.xpath("//tbody//tr[4]"));
//        System.out.println(trow1.getText());

//        WebElement trow1 = table.findElement(By.xpath("//tbody//tr[4]//td[3]"));
//        System.out.println(trow1.getText());

        List<WebElement> subject = table.findElements(By.xpath("//table[@name='BookTable']//tbody//tr//td[3]"));
        for (WebElement sub : subject) {
            System.out.println(sub.getText());
        }

        Thread.sleep(1000);


        WebElement table2 = driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));
        jsScroll(table2);






        Thread.sleep(3000);
        driver.quit();

    }

}
