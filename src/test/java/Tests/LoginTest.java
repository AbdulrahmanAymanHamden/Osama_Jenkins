package Tests;

import Pages.HomePage;
import Pages.SignUpLoginPage;
import TestData.LoginDataProvider;
import jdk.jfr.Description;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    HomePage homePage ;
    SignUpLoginPage signUpLoginPage;

    @Test(dataProvider = "loginData" , dataProviderClass = LoginDataProvider.class)
    @Description("Validate user login")
    public void validateUserLogin(String email , String password)
    {
        homePage = new HomePage(driver);
        signUpLoginPage = new SignUpLoginPage(driver);

        homePage.navigate();
        homePage.clickSignupLogin();
        signUpLoginPage.login(email , password);
        homePage.assertUserLoggedInSuccessfully();
    }
}
