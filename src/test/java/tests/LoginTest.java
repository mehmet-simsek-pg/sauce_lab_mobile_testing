package tests;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest{

    private static final Logger log = LoggerFactory.getLogger(LoginTest.class);

    @Test
    public void loginTest() {

        log.info("Login test başlıyor...");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.fillLoginMask("standard_user", "secret_sauce");
        log.debug("Login formu dolduruldu.");

        loginPage.clickLoginBtn();
        log.info("Login butonuna basıldı, test tamamlandı.");
    }
}
