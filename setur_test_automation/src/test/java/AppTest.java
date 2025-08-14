import org.junit.Assert;
import org.junit.Test;

import java.io.IOException;

public class AppTest extends BaseTest{

    @Test
    public void SeturTest() throws InterruptedException, IOException  {
MainPage obj = new MainPage();
        Assert.assertEquals("https://www.setur.com.tr/",obj.takeUrl());
        obj.wait(6);
        obj.closePopup();
        obj.acceptCookie();
        obj.checkOtel();
        obj.goSeturHome();
        obj.csvRead();
        obj.antalyaGit();
        obj.tarihSec();
        obj.yetiskinVeOdaSayisiBelirle();
        obj.wait(10);
        obj.randomSelectElement();
        obj.wait(1);
        obj.scrollingToEnd();
        obj.wait(2);
    }
}