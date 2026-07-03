package pageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertTrue;


public class MainPage {

    // вопрос 1
    private final By questionOne = By.id("accordion__heading-0");
    // ответ 1
    private final By answerOne = By.id("accordion__panel-0");
    // вопрос 2
    private final By questionTwo = By.id("accordion__heading-1");
    // ответ 2
    private final By answerTwo = By.id("accordion__panel-1");
    // вопрос 3
    private final By questionThree = By.id("accordion__heading-2");
    // ответ 3
    private final By answerThree = By.id("accordion__panel-2");
    // вопрос 4
    private final By questionFour = By.id("accordion__heading-3");
    // ответ 4
    private final By answerFour = By.id("accordion__panel-3");
    // вопрос 5
    private final By questionFive = By.id("accordion__heading-4");
    // ответ 5
    private final By answerFive = By.id("accordion__panel-4");
    // вопрос 6
    private final By questionSix = By.id("accordion__heading-5");
    // ответ 6
    private final By answerSix = By.id("accordion__panel-5");
    // вопрос 7
    private final By questionSeven = By.id("accordion__heading-6");
    // ответ 7
    private final By answerSeven = By.id("accordion__panel-6");
    // вопрос 8
    private final By questionEight = By.id("accordion__heading-7");
    // ответ 8
    private final By answerEight = By.id("accordion__panel-7");

    private final WebDriverWait wait;


    private WebDriver driver;
    private Object assertTrue;

    // открываем сайт
    public void openPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }
    // ожидание
    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // нажимаем на кнопку куки
    public void clickButtonCookie() {
        driver.findElement(By.id("rcc-confirm-button")).click();
    }

    // нажимаем на вопрос 1
    public void clickQuestionOne() {
        WebElement element = driver.findElement(By.id("accordion__heading-0"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
        driver.findElement(questionOne).click();
    }
    // нажимаем на вопрос 2
    public void clickQuestionTwo() {
        driver.findElement(questionTwo).click(); }
    // нажимаем на вопрос 3
    public void clickQuestionThree() {
        driver.findElement(questionThree).click();
    }
    // нажимаем на вопрос 4
    public void clickQuestionFour() {
        driver.findElement(questionFour).click();
    }
    // нажимаем на вопрос 5
    public void clickQuestionFive() {
        driver.findElement(questionFive).click();
    }
    // нажимаем на вопрос 6
    public void clickQuestionSix() {
        driver.findElement(questionSix).click();
    }
    // нажимаем на вопрос 7
    public void clickQuestionSeven() {
        driver.findElement(questionSeven).click();
    }
    // нажимаем на вопрос 8
    public void clickQuestionEight() {
        driver.findElement(questionEight).click();
    }

    // проверяем ответ 1
    public boolean checkAnswerOne() {
        return driver.findElement(answerOne).isDisplayed();
    }
    // проверяем ответ 2
    public boolean checkAnswerTwo() {
        return driver.findElement(answerTwo).isDisplayed();
    }
    // проверяем ответ 3
    public boolean checkAnswerThree() {
        return driver.findElement(answerThree).isDisplayed();
    }
    // проверяем ответ 4
    public boolean checkAnswerFour() {
        return driver.findElement(answerFour).isDisplayed();
    }
    // проверяем ответ 5
    public boolean checkAnswerFive() {
        return driver.findElement(answerFive).isDisplayed();
    }
    // проверяем ответ 6
    public boolean checkAnswerSix() {
        return driver.findElement(answerSix).isDisplayed();
    }
    // проверяем ответ 7
    public boolean checkAnswerSeven() {
        return driver.findElement(answerSeven).isDisplayed();
    }
    // проверяем ответ 8
    public boolean checkAnswerEight() {
        return driver.findElement(answerEight).isDisplayed();
    }

}
