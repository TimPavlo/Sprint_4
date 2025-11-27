package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private WebDriver driver;

    // Локатор для кнопки куки
    private final By cookieButton = By.xpath("//button[contains(text(), 'все привыкли')]");

    // Локаторы для раздела "Вопросы о важном"
    private final By questionCost = By.id("accordion__heading-0"); // Сколько это стоит? И как оплатить?
    private final By questionMultiple = By.id("accordion__heading-1"); // Хочу сразу несколько самокатов! Так можно?
    private final By questionRentalTime = By.id("accordion__heading-2"); // Как рассчитывается время аренды?
    private final By questionToday = By.id("accordion__heading-3"); // Можно ли заказать самокат прямо на сегодня?
    private final By questionExtend = By.id("accordion__heading-4"); // Можно ли продлить заказ или вернуть самокат раньше?
    private final By questionCharger = By.id("accordion__heading-5"); // Вы привозите зарядку вместе с самокатом?
    private final By questionCancel = By.id("accordion__heading-6"); // Можно ли отменить заказ?
    private final By questionMKAD = By.id("accordion__heading-7"); // Я живу за МКАДом, привезёте?

    // Локаторы для ответов
    private final By answerCost = By.id("accordion__panel-0");
    private final By answerMultiple = By.id("accordion__panel-1");
    private final By answerRentalTime = By.id("accordion__panel-2");
    private final By answerToday = By.id("accordion__panel-3");
    private final By answerExtend = By.id("accordion__panel-4");
    private final By answerCharger = By.id("accordion__panel-5");
    private final By answerCancel = By.id("accordion__panel-6");
    private final By answerMKAD = By.id("accordion__panel-7");

    // Кнопки заказа вверху и внизу страницы
    private final By orderButtonTop = By.className("Button_Button__ra12g");
    private final By orderButtonDown = By.xpath("(//button[text()='Заказать'])[2]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(URL);
    }

    public void acceptCookies() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(cookieButton));
        driver.findElement(cookieButton).click();
    }

    public void clickQuestion(int questionNumber) {
        try {
            By questionLocator = getQuestionLocator(questionNumber);

            // Скроллим к элементу
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", driver.findElement(questionLocator));

            // Ждём и кликаем
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(questionLocator));
            driver.findElement(questionLocator).click();

        } catch (Exception e) {
            System.out.println("Ошибка при клике на вопрос " + questionNumber + ": " + e.getMessage());
        }
    }

    public boolean isAnswerVisible(int questionNumber) {
        try {
            By answerLocator = getAnswerLocator(questionNumber);
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
            return driver.findElement(answerLocator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Метод для клика по верхней кнопке Заказать
    public void clickTopOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButtonTop));
        driver.findElement(orderButtonTop).click();
    }

    // Метод для клика по нижней кнопке Заказать со скроллом страницы
    public void clickDownOrderButton() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButtonDown));
        driver.findElement(orderButtonDown).click();
    }

    // Вспомогательные методы для получения локаторов
    private By getQuestionLocator(int questionNumber) {
        switch (questionNumber) {
            case 1:
                return questionCost;
            case 2:
                return questionMultiple;
            case 3:
                return questionRentalTime;
            case 4:
                return questionToday;
            case 5:
                return questionExtend;
            case 6:
                return questionCharger;
            case 7:
                return questionCancel;
            case 8:
                return questionMKAD;
            default:
                return questionCost;
        }
    }

    private By getAnswerLocator(int questionNumber) {
        switch (questionNumber) {
            case 1:
                return answerCost;
            case 2:
                return answerMultiple;
            case 3:
                return answerRentalTime;
            case 4:
                return answerToday;
            case 5:
                return answerExtend;
            case 6:
                return answerCharger;
            case 7:
                return answerCancel;
            case 8:
                return answerMKAD;
            default:
                return answerCost;
        }
    }
}

