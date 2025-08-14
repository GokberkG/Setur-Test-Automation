import com.opencsv.exceptions.CsvValidationException;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.opencsv.CSVReader;
import org.openqa.selenium.WebElement;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.StringJoiner;

public class MainPage extends BasePage {
    private Logger log = LogManager.getLogger(MainPage.class);

    By otel = By.xpath("//div[@class='TransparentStyles__HeaderContentWrapper-sc-52jc1a-3 jsquDl']/child::ul/child::li/child::a[text()='Otel']");
    By otelHover =By.xpath("//span[text()='Yurt İçi Otelleri']");
    By adclose= By.cssSelector("span.ins-close-button");
    By cookieAccept= By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll");
    By nereyeGideceksinizTextArea =By.cssSelector("input.SearchBarSearchInputStyle__SearchInput-sc-1ovz9w4-0.epQxRj");
    By seturHome = By.cssSelector("div.TransparentStyles__HeaderLogo-sc-52jc1a-10.cgAOqy img");
    By neKadarKalacaksiniz =By.xpath("//div[text()='Ne Kadar Kalacaksınız?']");
    By Antalya =By.xpath("//*[@id=\"__next\"]/div[3]/div[3]/div[1]/div[2]/div/div/div/div[2]/div[1]/div/div[2]/div/div/ul/div[1]/div/div/span/strong");
    By nereyeGideceksiniz =By.xpath("//div[text()='Nereye Gideceksiniz?']");
    By nextMounth = By.cssSelector("button.styled__StyledButton-sc-1i7jkmi-0.jBiEGt.DatePickerStyle__NavNextButton-sc-1yq2271-2.ihrCIi");
    By birNisan =By.xpath("//td[@aria-label='Choose Pazartesi, 1 Nisan 2024 as your check-in date. It’s available.']");
    By yediNisan =By.xpath("//td[@aria-label='Choose Pazar, 7 Nisan 2024 as your check-out date. It’s available.']");
    By kisiOdaSayisi =By.cssSelector("span.SearchGuestStyle__SearchGuestItemLabel-sc-txpuig-20.ftfJeQ");
    By yetiskinEkle =By.xpath("//span[text()='2']/parent::div/child::button[@data-testid='increment-button']");
    By yetiskinSayisi=By.cssSelector("button.CounterStyle__CounterButton-sc-1oucm61-1.bTTTYp + span[class='CounterStyle__CounterButtonLabel-sc-1oucm61-2 kjWoiD']");
    By araButton=By.cssSelector("button.styled__StyledButton-sc-1i7jkmi-0.iRHtqU");
    By digerBolgeler = By.xpath("//div[@class='styled__CheckboxContainer-sc-1t0ekn5-0 bVaLNy']");
    By endText =By.cssSelector("div.styled__TextContainer-sc-g6lxf7-1.ihOdzT");
String setururl;
    public String takeUrl(){
        setururl=driver.getCurrentUrl();//url alınır ve kaydedilir
        log.info("Url taken");
        log.info("Url: "+setururl);
        return setururl;
    }

    public void closePopup(){
        if (isElementVisible(adclose,2)&& isElementClickable(adclose,2)) {
            //eğerki pop up ekrana gelirse kapatır (gelmediği durumlar da if kullanılıp önce kontrol sağlanıp sonra tıklanır)
            click(adclose);
        }
        log.info("Pop up closed");
    }
    public void acceptCookie(){
        if (isElementVisible(cookieAccept,2)&& isElementClickable(cookieAccept,2)) {
            //cookie ekrana gelmediği durum olursa diye önce kontrol sağlanır sonra tıklanır
            click(cookieAccept);
        }
        log.info("Cookies accepted");
    }
public void checkOtel(){
    isElementVisible(otel,2);
    //otelin görünürlüğü kontrol edilir
    log.info("Otel is visiable");
    hoverElement(otel);
    //otel elemnti hoverlanır
    isElementVisible(otelHover,2);
    //otel elementinin içinde bir element kontrol edilir bunun nedeni o tab normal bir şekilde ekrana gelip gelmediğini görmek için
    log.info("Otel hover 'Yurt İçi Otelleri' is visiable");

}
public void goSeturHome(){
        isElementVisible(seturHome,2);
        isElementClickable(seturHome,2);
        //hoveri kapatmak için ana sayfa tuşuna tıklanır
        click(seturHome);
}
    String csvString;
public void csvRead(){
    String csvFile = "src/test/java/ExcelFile/Place.csv"; // CSV dosyasının yolu
    StringJoiner csvData = new StringJoiner("\n"); // satırları kontrol eder ve ekler

    try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
        String[] nextLine;
        while ((nextLine = reader.readNext()) != null) {
            StringJoiner rowJoiner = new StringJoiner("\t"); // satırları birleştirir
            for (String cell : nextLine) {
                rowJoiner.add(cell);
            }
            csvData.add(rowJoiner.toString());
        }
    } catch (IOException | CsvValidationException e) {
        e.printStackTrace();
    }
    log.info("CSV document readed and saved");
    csvString = csvData.toString(); // son hali csvString elementine atılır ve sonradan kullanmak için hazır tutulur
    }

public void antalyaGit() throws InterruptedException {
    if (isElementVisible(nereyeGideceksinizTextArea,2)&& isElementClickable(nereyeGideceksinizTextArea,2)) {
        //elementin tıklanabilirliği kontrol edilip csv dosyasından Antalya yazdırılır
        log.info("Nereye Gideceksiniz area is visiable and clickable");
        yellowAndClick(nereyeGideceksinizTextArea);
        log.info("Nereye Gideceksiniz clicked");
        sendKeys(nereyeGideceksinizTextArea,csvString);
        log.info("Antalya writed to text area from CSV file");
        waitBySeconds(1);
        yellowAndClick(Antalya);
    }
}
public void tarihSec() throws InterruptedException {
    //Ne kadar kalacaksınız alanı kontrol edilir sonrasında tıklanır while döngüsü ile 5 kez tarih ileri alınır sonrasında 1. ve 7. günler seçilir
    isElementVisible(neKadarKalacaksiniz,2);
    isElementClickable(neKadarKalacaksiniz,2);
    log.info("Ne kadar kalacaksınız area is visiable and clickable");
    yellowAndClick(neKadarKalacaksiniz);
    log.info("Ne kadar kalacaksınız clicked");
    int i = 1;
    if (isElementVisible(nextMounth,2)&& isElementClickable(nextMounth,2)){
    while(i <6) {
        yellowAndClick(nextMounth);
        waitBySeconds(1);
        log.info(i+". click to next mounth");
        i++;
    }
    yellowAndClick(birNisan);
    log.info("First day of April clicked");
    waitBySeconds(1);
    yellowAndClick(yediNisan);
    log.info("Seventh day of April clicked");
    }
}
    public void yetiskinVeOdaSayisiBelirle() throws InterruptedException {
    //lişi oda sayısı kısmında tıklanır ve yetişkin sayısı arttırılır sonrasında kontrol edilir sonrasında ara butonuna tıklanır
    yellowAndClick(kisiOdaSayisi);
    log.info("Kişi , Oda Sayısı clicked");
    yellowAndClick(yetiskinEkle);
    waitBySeconds(1);
        log.info("+ button clicked");
        String yetiskin;
        String three="3";
        yetiskin=findElementWait(yetiskinSayisi).getText();
        log.info("Yetişkin count saved");
        Assert.assertEquals(three,yetiskin);
        log.info("Yetişkin count checked");
        yellowAndClick(araButton);
        log.info("Ara button clicked");
    }
    public void randomSelectElement(){
    //bir liste açılıp elemntler içerisine kaydedilir sonrasında random metodu kullanrak rastgele gir element belirlenir ve sonrasında tıklanır
        List<WebElement> elements = findElementsWait(digerBolgeler);
        log.info("Diğer bölgeler saved");
        Random random = new Random();
        int randomIndex = random.nextInt(elements.size());
        log.info("Selecting element randomly");
        WebElement randomElement = elements.get(randomIndex);
        randomElement.click();
        log.info("Clicked to random element");
    }

    public void scrollingToEnd(){
    //sayfa sonundaki Antalya Otelleri ve En Uygun Antalya Otel Fiyatları'na kadar scroll edilir
    scrollElementIntoView(endText);
    log.info("Page Scrolled to Antalya Otelleri ve En Uygun Antalya Otel Fiyatları");
    }
    public void wait(int seconds) throws InterruptedException {
    // app test kısmında istenilen kadar saniye beklemek için oluşturuldu
        waitBySeconds(seconds);
    }
}
