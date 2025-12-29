package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FrameClass1 {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Frames.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
        Thread.sleep(1000);

        WebElement f1 = driver.findElement(By.xpath("//div[@id='Multiple']//iframe"));
        driver.switchTo().frame(f1);

        WebElement f2 = driver.findElement(By.xpath("//h5[text()='Nested iFrames']/..//iframe"));
        driver.switchTo().frame(f2);

        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Saranya");


        Thread.sleep(2000);
      // driver.quit();


    }


}
