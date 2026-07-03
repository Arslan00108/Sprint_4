package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestPage {


    private final By buttonOrder = By.className("Button_Button__ra12g"); // верхняя кнопка заказать
    private final By buttonBottomOrder = By.cssSelector(".Button_UltraBig__UU3Lp"); // нижняя кнопка заказать
    private final By enterName = By.cssSelector("input[placeholder*='Имя']"); // поле имя
    private final By enterLastName = By.cssSelector("input[placeholder*='Фамилия']"); // поле фамилия
    private final By enterAdress = By.cssSelector("input[placeholder*='Адрес: куда привезти заказ']"); // поле адрес
    private final By fieldMetro = By.cssSelector("input[placeholder*='Станция метро']"); // поле метро
    private final By chooseMetro = By.xpath("html/body/div[@id='root']/div/div/div/div/div/div[@class='select-search__select']/ul/li[4]"); // выбор метро из списка
    private final By enterPhone = By.cssSelector("input[placeholder*='Телефон: на него позвонит курьер']"); // поле телефон
    private final By buttonNext = By.cssSelector(".Button_Middle__1CSJM"); // кнопка далее
    private final By whenToBringScooter = By.cssSelector("input[placeholder*='Когда привезти самокат']"); // поле когда привезти самокат
    private final By chooseDate = By.cssSelector(".react-datepicker__day.react-datepicker__day--028"); // выбор даты
    private final By rentalPeriod = By.className("Dropdown-placeholder"); // поле срок аренды
    private final By chooseRentalPeriod = By.xpath(".//div[starts-with(@class,'Dropdown-option') and contains(text(),'сутки')]"); // выбор срока аренды
    private final By choseColour = By.id("black"); // выбор цвета
    private final By buttonNextOrder = By.xpath(".//button[starts-with(@class,'Button_Button__ra12g Button_Middle__1CSJM') and contains(text(),'Заказать')]"); // кнопка заказать
    private final By buttonYes = By.xpath(".//button[starts-with(@class,'Button_Button__ra12g Button_Middle__1CSJM') and contains(text(),'Да')]"); // кнопка да
    private final By orderWindowCompleted = By.xpath(".//*[contains(text(), 'Заказ оформлен') and starts-with(@class, 'Order_ModalHeader')]"); // окно заказ оформлен
    private final WebDriverWait wait; // ожидание


    private WebDriver driver;

    // открываем сайт
    public void openPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }
    // ожидание
    public TestPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // нажимаем на кнопку куки
    public void clickButtonCookie() {

        driver.findElement(By.id("rcc-confirm-button")).click();
    }
    // нажимаем кнопку "заказать"
    public void clickButtonOrder() {
        driver.findElement(buttonOrder).click();
    }
    // нажимаем нижнюю кнопку "заказать"
    public void clickButtonBottomOrder() {
        WebElement element = driver.findElement(By.cssSelector(".Button_UltraBig__UU3Lp"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(buttonBottomOrder).click();
    }
    // вводим имя
    public void enterNameField(String enterName) {

        driver.findElement(this.enterName).sendKeys(enterName);
    }
    // вводим фамилию
    public void enterLastNameField(String enterLastName) {
        driver.findElement(this.enterLastName).sendKeys(enterLastName);
    }
    // вводим адрес
    public void enterAdressField() {

        driver.findElement(enterAdress).sendKeys("Пушкина 3");
    }
    // клик по полю метро
    public void clickFieldMetro() {

        driver.findElement(fieldMetro).click();
    }
    // выбираем метро
    public void listChooseMetro() {

        driver.findElement(chooseMetro).click();
    }
    // вводим телефон
    public void enterPhoneField() {

        driver.findElement(enterPhone).sendKeys("89997771122");
    }
    // нажимаем кнопку "далее"
    public void clickButtonNext() {

        driver.findElement(buttonNext).click();
    }
    // клик по полю когда привезти самокат
    public void clickWhenToBringScooter() {

        driver.findElement(whenToBringScooter).click();
    }
    // выбираем дату
    public void clickChooseDate() {

        driver.findElement(chooseDate).click();
    }
    // клик по полю срок аренды
    public void clickRentalPeriod() {

        driver.findElement(rentalPeriod).click();
    }
    // выбираем срок аренды
    public void clickChooseRentalPeriod() {

        driver.findElement(chooseRentalPeriod).click();
    }
    // выбираем цвет
    public void clickChoseColour() {

        driver.findElement(choseColour).click();
    }
    // нажимаем кнопку "заказать"
    public void clickButtonNextOrder() {

        driver.findElement(buttonNextOrder).click();
    }
    // нажимаем кнопку "да"
    public void clickButtonYes() {

        driver.findElement(buttonYes).click();
    }
    // появилось окно "заказ оформлен"
    public boolean isOrderWindowCompleted() {
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.visibilityOfElementLocated(orderWindowCompleted));
        return driver.findElement(orderWindowCompleted).isDisplayed();
    }
}