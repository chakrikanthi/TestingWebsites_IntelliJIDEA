import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class seleniumtest {
    @Test
    void setup() throws InterruptedException {
        //System.setProperty("Webdriver.chrome.driver",System.getProperty("user.dir")+"/src/test/resources/chromedriver-win64/chromedriver.exe");
        WebDriver driver= new ChromeDriver();
        driver.get("https://tutorialsninja.com/demo/index.php");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//input[@class='form-control input-lg']")).sendKeys("imac");
        driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
        driver.findElement(By.xpath("//a[text()='iMac']")).click();
        driver.findElement(By.xpath("//button[@id='button-cart']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[text()='shopping cart']")).click();
        System.out.println(driver.getTitle());
        driver.quit();
    }
}
