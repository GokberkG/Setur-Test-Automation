import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;


public class BaseTest {
    public static WebDriver driver;

    private Logger log = LogManager.getLogger(BaseTest.class);

    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        DesiredCapabilities capabilities = new DesiredCapabilities();
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("disable-infobars");
        chromeOptions.addArguments("disable-translate");
        //işimize engel olabilecek bildirim , google translate ve benzeri durumları kapatır
        chromeOptions.merge(capabilities);
        driver = new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get("https://www.setur.com.tr/");
        //setur urlsine gidilir
        log.info("Driver Has Been Started");
    }

    @After
    public void tearDown(){
        driver.quit();
        //driver sonlandırılır
        log.info("Driver Downed");
    }

}
