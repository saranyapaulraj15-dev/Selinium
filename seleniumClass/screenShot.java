package seleniumClass;

import com.google.common.io.Files;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.List;


public class screenShot {

    public static WebDriver driver;

    public static void screenshot(String img) throws IOException {

        TakesScreenshot ss=(TakesScreenshot)driver;

        File screenshotAs = ss.getScreenshotAs(OutputType.FILE);

        File path=new File("C:\\Users\\Admin\\IdeaProjects\\first_class\\target\\"+img+".png");

        Files.copy(screenshotAs,path);

    }



    public static void main(String[] args) throws InterruptedException, IOException {

         driver=new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.nykaa.com/");


        screenshot("nykaa");


        WebElement headermenu = driver.findElement(By.id("headerMenu"));

        File screenshotAs1 = headermenu.getScreenshotAs(OutputType.FILE);

        File path1=new File("C:\\Users\\Admin\\IdeaProjects\\first_class\\target\\header.png");

        Files.copy(screenshotAs1,path1);

        Thread.sleep(3000);

        WebElement element = driver.findElement(By.xpath("//div[@class='css-sd9a0y']"));

        JavascriptExecutor js=(JavascriptExecutor)driver;

        js.executeScript("arguments[0].scrollIntoView()",element);



        File screenshotAs2 = element.getScreenshotAs(OutputType.FILE);

        File path2=new File("C:\\Users\\Admin\\IdeaProjects\\first_class\\target\\nextpage.png");

        Files.copy(screenshotAs2,path2);

        Thread.sleep(5000);

        driver.quit();

    }

}
