import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoogleTest {

@Test
public void testGoogle() throws InterruptedException {

System.setProperty("webdriver.chrome.driver",
"C:\\WebDriver\\chromedriver-win64\\chromedriver.exe");

ChromeOptions options = new ChromeOptions();
options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

WebDriver driver = new ChromeDriver(options);

driver.get("https://www.google.com");

System.out.println(driver.getTitle());

Thread.sleep(5000);   // wait 5 seconds

driver.quit();

}
}