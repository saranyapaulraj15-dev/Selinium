package seleniumClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.awt.event.KeyEvent;

public class robotClass {

    public static void main(String[] args) throws InterruptedException, AWTException {


        ChromeDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        ;

        driver.get("https://www.ilovepdf.com/word_to_pdf");


        Thread.sleep(1000);

        WebElement pickfiles = driver.findElement(By.id("pickfiles"));

        pickfiles.click();

        Thread.sleep(1000);

        Robot robot = new Robot();

        robot.keyPress(KeyEvent.VK_D);
        robot.keyRelease(KeyEvent.VK_D);
        Thread.sleep(1000);
        robot.keyPress(KeyEvent.VK_DOWN);
        Thread.sleep(500);
        robot.keyPress(KeyEvent.VK_DOWN);
        Thread.sleep(500);
        robot.keyPress(KeyEvent.VK_DOWN);
        Thread.sleep(500);
        robot.keyPress(KeyEvent.VK_ENTER);

        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(500);
        robot.keyPress(KeyEvent.VK_SHIFT);
        robot.keyPress(KeyEvent.VK_T);
        robot.keyRelease(KeyEvent.VK_SHIFT);
        robot.keyRelease(KeyEvent.VK_T);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_DOWN);
        Thread.sleep(500);
        robot.keyPress(KeyEvent.VK_ENTER);

        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(3000);
        driver.quit();
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_ALT);

        robot.keyPress(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_TAB);

        Thread.sleep(2000);
        robot.keyRelease(KeyEvent.VK_ALT);


        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_ALT);

        robot.keyPress(KeyEvent.VK_TAB);
        robot.keyRelease(KeyEvent.VK_TAB);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_RIGHT);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_RIGHT);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_RIGHT);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_RIGHT);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_RIGHT);
        Thread.sleep(2000);
        robot.keyRelease(KeyEvent.VK_ALT);
        Thread.sleep(2000);
        robot.keyPress(KeyEvent.VK_S);
        robot.keyPress(KeyEvent.VK_A);
        robot.keyPress(KeyEvent.VK_R);
        robot.keyPress(KeyEvent.VK_A);
        robot.keyPress(KeyEvent.VK_N);
        robot.keyPress(KeyEvent.VK_Y);
        robot.keyPress(KeyEvent.VK_A);






    }

}
