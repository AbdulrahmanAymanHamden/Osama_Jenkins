package TestData;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData()
    {
        return new Object[][]{
                {"abdo.ayman.ha@gmail.com" , "123456"},
                {"osama@gmail.com","111111"},
                {"abdo.ayman.ha222@gmail" , "123456"}
        };
    }

}
