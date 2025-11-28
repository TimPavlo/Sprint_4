package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private static final String URL = "https://qa-scooter.praktikum-services.ru/";
    private WebDriver driver;

    // Локатор для кнопки куки
    private final By cookieButton = By.xpath("//button[contains(text(), 'все привыкли')]");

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
            By questionLocator = By.id("accordion__heading-" + questionNumber);
            WebElement questElement = driver.findElement(questionLocator);

            // Скроллим к элементу
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", questElement);

            // Ждём и кликаем
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(questionLocator));
            questElement.click();

        } catch (Exception e) {
            System.out.println("Ошибка при клике на вопрос " + questionNumber + ": " + e.getMessage());
        }
    }

    public String getAnswerText(int questionNumber) {
        try {
            By answerLocator = By.id("accordion__panel-" + questionNumber);
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(answerLocator));
            return driver.findElement(answerLocator).getText().trim();
        } catch (Exception e) {
            return "Ответ не найден: " + e.getMessage();
        }
    }

    public boolean isAnswerVisible(int questionNumber) {
        try {
            By answerLocator = By.id("accordion__panel-" + questionNumber);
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
}

