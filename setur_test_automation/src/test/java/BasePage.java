import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import java.time.Duration;
import java.util.List;

public class BasePage extends BaseTest {

    FluentWait<WebDriver> wait;
    static WebDriver driver;

    public BasePage(){
        this.driver= BaseTest.driver;

        wait = setFluentWait(15);
    }

    public FluentWait<WebDriver> setFluentWait(long timeout){

        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(NoSuchElementException.class);
    }
    public List<WebElement> findElementsWait(By by){
// elementleri bulurken ekranda çıkma süresini de hesap edip beklenir sonrasında elementler kayıt edilir
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(by));
    }
    public WebElement findElementWait(By by){
// element bulurken ekranda çıkma süresini de hesap edip beklenir sonrasında element kayıt edilir
        return wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }
    public WebElement findElement(By locater){
        //element bulunur
        return driver.findElement(locater);
    }

    public void click(By locater){
        //element beklenip bulunduktan sonra tıklama fonksiyonu
        findElementWait(locater).click();
    }

    public void waitBySeconds(long seconds) throws InterruptedException {
// test içerisinde saniye olarak bekleme oluşturur
        Thread.sleep(seconds*1000);
    }

    public void sendKeys(By locater,String text){
        //bulunan elemente veri göndermeyi sağlar
        findElementWait(locater).sendKeys(text);

    }

    public void hoverElement(By locater){
        // bulunan elementi hover eder
        Actions actions = new Actions(driver);
        actions.moveToElement(findElementWait(locater)).build().perform();
    }

    public void scrollElementIntoView(By locater){
        // istenen elemente kadar sayfayı kaydırma fonksiyonu
        JavascriptExecutor js =(JavascriptExecutor) driver;
        WebElement element= driver.findElement(locater);
        js.executeScript("arguments[0].scrollIntoView(true)",element);
    }


    public String getText(By locater){
        //istenilen elementteki texti alma fonksiyonu
        return  findElementWait(locater).getText();
    }


    public void pasteSelection(){
        // klavye üzerinde (CTRL+V) yapıştır işlemi yapılır
        new Actions(driver).keyDown(Keys.LEFT_CONTROL).sendKeys("v").keyUp(Keys.LEFT_CONTROL).perform();
    }

    public void pressEnter(){
        // klavye üzerinde enter işlemi yapılır
        Actions builder = new Actions(driver);
        builder.keyDown(Keys.RETURN).keyUp(Keys.RETURN).build().perform();

    }

    public boolean isElementVisible(By by, long timeout){
// elementin görünür olup olmadığı kontrol edilir
        try {
            setFluentWait(timeout).until(ExpectedConditions.visibilityOfElementLocated(by));
            return true;
        }catch (Exception e){
            return false;
        }
    }


    public boolean isElementClickable(By by, long timeout){
// elementin tıklanabilir olup olmadığı kontrol edilir
        try {
            setFluentWait(timeout).until(ExpectedConditions.elementToBeClickable(by));
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public static void yellowAndClick(By locater) {
        // tıklanacak elementi sarı renk ile işaretleyip tıklama fonksiyonu
        WebElement element = driver.findElement(locater);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.backgroundColor='yellow';", element);
        element.click();
    }
    public static void yellow(By locater) {
        // seçilen elementi sarı şekilde belirtir
        WebElement element = driver.findElement(locater);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.backgroundColor='yellow';", element);
    }
}
