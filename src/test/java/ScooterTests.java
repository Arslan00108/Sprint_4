import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pageObjects.MainPage;

public class ScooterTests {

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();

    @Test
    public void checkButtonDropDownText() {
        WebDriver driver = factoryDriver.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openPage();
        mainPage.clickButtonCookie();
        mainPage.clickQuestionOne();
        mainPage.checkAnswerOne();
        mainPage.clickQuestionTwo();
        mainPage.checkAnswerTwo();
        mainPage.clickQuestionThree();
        mainPage.checkAnswerThree();
        mainPage.clickQuestionFour();
        mainPage.checkAnswerFour();
        mainPage.clickQuestionFive();
        mainPage.checkAnswerFive();
        mainPage.clickQuestionSix();
        mainPage.checkAnswerSix();
        mainPage.clickQuestionSeven();
        mainPage.checkAnswerSeven();
        mainPage.clickQuestionEight();
        mainPage.checkAnswerEight();
    }

}