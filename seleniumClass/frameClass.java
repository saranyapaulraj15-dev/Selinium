package seleniumClass;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class frameClass {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        WebElement app = driver.findElement(By.xpath("//a[@aria-label='Google apps']"));
        app.click();
        Thread.sleep(1000);

        WebElement frame1 = driver.findElement(By.name("app"));
        driver.switchTo().frame(frame1);

        WebElement youtube = driver.findElement(By.xpath("//span[@data-text='YouTube']"));
        youtube.click();


        Thread.sleep(2000);
        driver.quit();



    }

}
