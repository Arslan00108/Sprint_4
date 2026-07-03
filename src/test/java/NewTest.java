import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.TestPage;





    @RunWith(Parameterized.class)
    public class NewTest {
        private WebDriver driver;
        private TestPage page;
        private final String enterName;
        private final String enterLastName;

        public NewTest(String enterName, String enterLastName) {
            this.enterName = enterName;
            this.enterLastName = enterLastName;
        }
        public void setUp() {
            driver = new ChromeDriver();
            page = new TestPage(driver);
        }

        @Parameterized.Parameters
        public static Object[][] getNames() {
            return new Object[][] {
                    { "Егор","Белов" },
                    { "Роман","Столбов" },
            };

        }

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();

    @Test
    public void orderSamokatTest() {
        WebDriver driver = factoryDriver.getDriver();
        TestPage testPage = new TestPage(driver);
        testPage.openPage();
        testPage.clickButtonCookie();
        testPage.clickButtonOrder(); // кнопка "Заказать"
        testPage.enterNameField(enterName);
        testPage.enterLastNameField(enterLastName);
        testPage.enterAdressField();
        testPage.clickFieldMetro();
        testPage.listChooseMetro();
        testPage.enterPhoneField();
        testPage.clickButtonNext();
        testPage.clickWhenToBringScooter();
        testPage.clickChooseDate();
        testPage.clickRentalPeriod();
        testPage.clickChooseRentalPeriod();
        testPage.clickChoseColour();
        testPage.clickButtonNextOrder();
        testPage.clickButtonYes();
        testPage.isOrderWindowCompleted();

    }
}
