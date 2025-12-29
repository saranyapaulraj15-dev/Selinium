package seleniumClass;

import com.google.common.io.Files;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class firstProject {
    public static WebDriver driver;
    public  static void jsClass(WebElement scroll)
    {

        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView()",scroll);

    }


    public static void screenshot(String img) throws IOException {

        TakesScreenshot ss=(TakesScreenshot)driver;

        File screenshotAs = ss.getScreenshotAs(OutputType.FILE);

        File path=new File("C:\\Users\\Admin\\IdeaProjects\\first_class\\target\\"+img+".png");

        Files.copy(screenshotAs,path);

    }
    public static void main(String[] args) throws InterruptedException, IOException {

        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");

        List<WebElement> list = driver.findElements(By.xpath("//div[@class='zj_MPn k917Wb']"));

        for(WebElement l : list)
        {
            System.out.println(l.getText());

        }

//        String fileLocation = "C:\\Users\\Admin\\IdeaProjects\\first_class\\Test-data\\flipkart.xlsx";
//        XSSFWorkbook wbook = new XSSFWorkbook(fileLocation);
//        XSSFSheet sheetAt = wbook.getSheetAt(0);
//
//        int rowCount = sheetAt.getPhysicalNumberOfRows();
//        int cellCount = sheetAt.getRow(0).getPhysicalNumberOfCells();
//
//        for(int i = 1; i < rowCount; i++) {
//            XSSFRow row = sheetAt.getRow(i);
//            for(int j = 0; j < cellCount;j++){
//                XSSFCell cell = row.getCell(0);
//                String productName = cell.getStringCellValue();
//
//                WebElement searchbar = driver.findElement(By.name("q"));
//                searchbar.sendKeys(productName, Keys.ENTER);
//                Thread.sleep(2000);
//                driver.navigate().back();
//                Thread.sleep(1000);
//            }
//        }

        WebElement searchbar = driver.findElement(By.name("q"));
                searchbar.sendKeys("Mobile 5g",Keys.ENTER);
                Thread.sleep(2000);

        driver.navigate().forward();
        WebElement product = driver.findElement(By.xpath("//div[text()='Apple']"));
        product.click();


        Thread.sleep(2000);

        driver.findElement(By.xpath("//div[text()='OPPO']")).click();
        Thread.sleep(1000);

        WebElement product1 = driver.findElement(By.xpath("//div[@class='nZIRY7']"));
        product1.click();
        Thread.sleep(2000);

        Set<String> window = driver.getWindowHandles();
        List<String> w=new ArrayList<>(window);
        driver.switchTo().window(w.get(1));
        WebElement cart = driver.findElement(By.xpath("//button[@class='dSM5Ub ugg2XR IUmgrZ']"));
        jsClass(cart);
        cart.click();
        Thread.sleep(2000);


        WebElement plus = driver.findElement(By.xpath("//button[@class='YRzP7Q'][2]"));
        jsClass(plus);
        Thread.sleep(2000);
        plus.click();
        Thread.sleep(1000);

        WebElement pricedetails = driver.findElement(By.xpath("//div[@class='lG8ovY']"));
        File screenshotAs1 = pricedetails.getScreenshotAs(OutputType.FILE);
        File path1=new File("C:\\Users\\Admin\\IdeaProjects\\first_class\\target\\pricedetail.png");
        Files.copy(screenshotAs1,path1);
        driver.navigate().back();


        driver.navigate().refresh();
        Thread.sleep(1000);
        WebElement element = driver.findElement(By.xpath("//button[@type='button']"));
        jsClass(element);
        element.click();



        driver.findElement(By.xpath("//div[@class='gWHkja']")).click();
        Thread.sleep(1000);

        WebElement element1 = driver.findElement(By.xpath("//div[@class='_1UkyFI']"));
        String text=element1.getText();
        System.out.println(text);
        Thread.sleep(1000);

        WebElement element2 = driver.findElement(By.xpath("//span[@role='button']"));
        element2.click();
        Thread.sleep(1000);

        WebElement youtube = driver.findElement(By.xpath("//a[@aria-label='YouTube']"));
        youtube.click();
        Thread.sleep(1000);

        WebElement video = driver.findElement(By.xpath("(//img[contains(@class,'ytCoreImageHost ytCoreImageFillParentHeight')])[2]"));
        video.click();

        Thread.sleep(500);
        WebElement mute = driver.findElement(By.xpath("//button[@aria-label='Mute' or contains(@aria-label,'Mute')]"));
        mute.click();

        Thread.sleep(2000);
        WebElement duration = driver.findElement(By.xpath("//span[@class='ytp-time-duration']"));
        String timeText = duration.getText();
        System.out.println("Time = "+timeText);

        String[] time = timeText.split(":");
        System.out.println(time);
        int minute = Integer.parseInt(time[0]);
        int seconds = Integer.parseInt(time[1]);
        int totalMillis = (minute * 60 + seconds) * 1000;
        Thread.sleep(totalMillis);
        driver.navigate().back();
        driver.navigate().refresh();

        WebElement subscribe = driver.findElement(By.xpath("//button[@aria-label='Subscribe']"));
        subscribe.click();
        Thread.sleep(2000);

        WebElement signin = driver.findElement(By.xpath("//a[@aria-label='Sign in']"));
        signin.click();
        Thread.sleep(2000);

        WebElement identifierId = driver.findElement(By.id("identifierId"));
        identifierId.sendKeys("saranyapaulraj11@gmail.com");
        Thread.sleep(3000);

        driver.findElement(By.id("identifierNext")).click();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(500);
        driver.navigate().back();
        Thread.sleep(3000);

        WebElement insta= driver.findElement(By.xpath("//a[normalize-space(text())='instagram.com/flipkart']"));
        insta.click();
        Thread.sleep(4000);
//        wbook.close();
        driver.quit();

    }
}
