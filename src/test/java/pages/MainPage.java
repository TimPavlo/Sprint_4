package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private WebDriver driver;

    //Локатор для кнопки куки
    private By cookieButton = By.xpath("//button[contains(text(), 'все привыкли')]");

    // Локаторы для раздела "Вопросы о важном"
    private By question1 = By.id("accordion__heading-0"); // Сколько это стоит? И как оплатить?
    private By question2 = By.id("accordion__heading-1"); // Хочу сразу несколько самокатов! Так можно?
    private By question3 = By.id("accordion__heading-2"); // Как рассчитывается время аренды?
    private By question4 = By.id("accordion__heading-3"); // Можно ли заказать самокат прямо на сегодня?
    private By question5 = By.id("accordion__heading-4"); // Можно ли продлить заказ или вернуть самокат раньше?
    private By question6 = By.id("accordion__heading-5"); // Вы привозите зарядку вместе с самокатом?
    private By question7 = By.id("accordion__heading-6"); // Можно ли отменить заказ?
    private By question8 = By.id("accordion__heading-7"); // Я живу за МКАДом, привезёте?

    //Локаторы для ответов
    private By answer1 = By.id("accordion__panel-0");
    private By answer2 = By.id("accordion__panel-1");
    private By answer3 = By.id("accordion__panel-2");
    private By answer4 = By.id("accordion__panel-3");
    private By answer5 = By.id("accordion__panel-4");
    private By answer6 = By.id("accordion__panel-5");
    private By answer7 = By.id("accordion__panel-6");
    private By answer8 = By.id("accordion__panel-7");

    //Кнопки заказа вверху и внизу страницы
    private By orderButtonTop = By.className("Button_Button__ra12g");
    private By orderButtonDown = By.xpath("(//button[text()='Заказать'])[2]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    public void acceptCookies() {
        //Ожидание и проверка наличия кнопки куки с её нажатием
        try {
            Thread.sleep(3000);
            if (driver.findElements(cookieButton).size() > 0) {
                driver.findElement(cookieButton).click();
                System.out.println("Куки приняты!");
            } else {
                System.out.println("Кнопка куки не найдена");
            }
        } catch (Exception e) {
            System.out.println("Ошибка при принятии куки: " + e.getMessage());
        }
    }

    public void checkSiteOpened() {
        System.out.println("Сайт Яндекс Самокат открыт!");
        System.out.println("Заголовок страницы: " + driver.getTitle());
    }

    public void clickQuestion(int questionNumber) {
        if (questionNumber == 1) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question1));
            driver.findElement(question1).click();
            System.out.println("Кликнули на вопрос: Сколько это стоит? И как оплатить?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 2) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question2));
            driver.findElement(question2).click();
            System.out.println("Кликнули на вопрос: Хочу сразу несколько самокатов! Так можно?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 3) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question3));
            driver.findElement(question3).click();
            System.out.println("Кликнули на вопрос: Как рассчитывается время аренды?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 4) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question4));
            driver.findElement(question4).click();
            System.out.println("Кликнули на вопрос: Можно ли заказать самокат прямо на сегодня?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 5) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question5));
            driver.findElement(question5).click();
            System.out.println("Кликнули на вопрос: Можно ли продлить заказ или вернуть самокат раньше?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 6) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question6));
            driver.findElement(question6).click();
            System.out.println("Кликнули на вопрос: Вы привозите зарядку вместе с самокатом?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 7) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question7));
            driver.findElement(question7).click();
            System.out.println("Кликнули на вопрос: Можно ли отменить заказ?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        } else if (questionNumber == 8) {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(question8));
            driver.findElement(question8).click();
            System.out.println("Кликнули на вопрос: Я живу за МКАДом, привезёте?");
            try { Thread.sleep(1500);} catch (Exception e) {}
        }
    }

    public void checkAnswerVisible(int questionNumber) {
        try {
            boolean isVisible = false;
            String answerText = "";

            switch (questionNumber) {
                case 1:
                    isVisible = driver.findElement(answer1).isDisplayed();
                    answerText = driver.findElement(answer1).getText();
                    break;
                case 2:
                    isVisible = driver.findElement(answer2).isDisplayed();
                    answerText = driver.findElement(answer2).getText();
                    break;
                case 3:
                    isVisible = driver.findElement(answer3).isDisplayed();
                    answerText = driver.findElement(answer3).getText();
                    break;
                case 4:
                    isVisible = driver.findElement(answer4).isDisplayed();
                    answerText = driver.findElement(answer4).getText();
                    break;
                case 5:
                    isVisible = driver.findElement(answer5).isDisplayed();
                    answerText = driver.findElement(answer5).getText();
                    break;
                case 6:
                    isVisible = driver.findElement(answer6).isDisplayed();
                    answerText = driver.findElement(answer6).getText();
                    break;
                case 7:
                    isVisible = driver.findElement(answer7).isDisplayed();
                    answerText = driver.findElement(answer7).getText();
                    break;
                case 8:
                    isVisible = driver.findElement(answer8).isDisplayed();
                    answerText = driver.findElement(answer8).getText();
                    break;
            }

            System.out.println("Ответ " + questionNumber + "виден: " + isVisible);
            System.out.println("Текст ответа: " + answerText.substring(0, Math.min(50, answerText.length())) + "...");

            if (!isVisible) {
                System.out.println("Ошибка: Ответ не отображается для вопроса " + questionNumber);
            } else {
                System.out.println("Успех: Ответ отображается правильно");
            }
        }
        catch(Exception e){
                System.out.println("Ошибка при проверке ответа " + questionNumber + ": " + e.getMessage());
            }
        }


    // Метод для клика по верхней кнопке "Заказать"
    public void clickTopOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButtonTop));
        driver.findElement(orderButtonTop).click();
        System.out.println("Кликнули по верхнюю кнопку <Заказать>");
    }

    // Метод для клика по нижней кнопке "Заказать" со скролом страницы
    public void clickDownOrderButton() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButtonDown));
        driver.findElement(orderButtonDown).click();
        System.out.println("Кликнули по нижнюю кнопку <Заказать>");
    }
}
