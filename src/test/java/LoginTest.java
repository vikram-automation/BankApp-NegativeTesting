import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginTest {
    public static void main(String[]args){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\vikram\\Downloads\\chromedriver-win32 (4)\\chromedriver-win32\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaebank.ccbp.tech/ebank/login");
        WebElement useridel = driver.findElement(By.id("userIdInput"));
        useridel.sendKeys("142420");
        System.out.println("username entered");
        WebElement passwordel = driver.findElement(By.id("pinInput"));
        passwordel.sendKeys("231224");
        System.out.println("password entered");
        WebElement loginel = driver.findElement(By.className("login-button"));
        loginel.submit();
        System.out.println("Submitted login details");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errormsgel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("error-message-text")));
        String actualerrortext = errormsgel.getText();
        System.out.println("USER ID AND PIN DIDN'T MATCH " + actualerrortext);
        if(actualerrortext.contains("didn't match")){
            System.out.println("true");
        }else{
            System.out.println("false");
        }



    }
}
