package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;

    // Локаторы для первой страницы заказа
    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    private final By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath("//button[text()='Далее']");

    // Локаторы для второй страницы заказа
    private final By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodField = By.xpath("//div[text() = '* Срок аренды']");
    private final By blackColorCheckbox = By.id("black");
    private final By greyColorCheckbox = By.id("grey");
    private final By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By finalOrderButton = By.xpath("//button[text()='Заказать' and @class='Button_Button__ra12g Button_Middle__1CSJM']");

    // Локаторы для всплывающего окна подтверждения
    private final By confirmButton = By.xpath("//button[text()='Да']");
    private final By successPopup = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    // Конструктор
    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Метод для ввода имени
public void enterName(String name) {
    driver.findElement(nameField).sendKeys(name);
}

    // Метод для ввода фамилии
public void enterLastName(String lastName) {
    driver.findElement(lastNameField).sendKeys(lastName);
}

    // Метод для ввода адреса
public void enterAddress(String address) {
    driver.findElement(addressField).sendKeys(address);
}

    // Метод для выбора станции метро
public void enterMetroStation(String metro) {
    driver.findElement(metroField).click();
    driver.findElement(metroField).sendKeys(metro);

    By stationOption = By.xpath("//div[text()='" + metro + "']");
    new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.elementToBeClickable(stationOption));
    driver.findElement(stationOption).click();
}

    // Метод для ввода телефона
public void enterPhone(String phone) {
    driver.findElement(phoneField).sendKeys(phone);
}

    // Метод для нажатия кнопки Далее
public void clickNextButton() {
    driver.findElement(nextButton).click();
}

    // Метод для заполнения всей первой страницы заказа
public void fillFirstPage(String name, String lastName, String address, String metro, String phone) {
    enterName(name);
    enterLastName(lastName);
    enterAddress(address);
    enterMetroStation(metro);
    enterPhone(phone);
    clickNextButton();
}

    // Методы для второй страницы заказа
public void enterDeliveryDate(String date) {
        driver.findElement(dateField).sendKeys(date);
    }

    public void selectRentalPeriod() {
        driver.findElement(rentalPeriodField).click();
        driver.findElement(By.xpath("//div[@class='Dropdown-option' and text()='трое суток']")).click();
        }

    public void selectColor(String color) {
        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
        } else if (color.equals("grey")) {
            driver.findElement(greyColorCheckbox).click();
        }
    }

    public void enterComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
    }

    public void clickFinalOrderButton() {
        driver.findElement(finalOrderButton).click();
    }

    // Метод для подтверждения заказа
    public void confirmOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(confirmButton));
        driver.findElement(confirmButton).click();
    }

    // Метод для проверки успешного оформления заказа
    public boolean isOrderSuccess() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(successPopup));
            return driver.findElement(successPopup).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Метод для оформления полного заказа
    public void completeFullOrder(String date, String color, String comment) {
        enterDeliveryDate(date);
        closeDatePicker();
        enterComment("");
        selectRentalPeriod();
        selectColor(color);
        enterComment(comment);
        clickFinalOrderButton();
        confirmOrder();
    }

    // Метод для закрытия календаря
    private void closeDatePicker() {
       try {
           driver.findElement(dateField).sendKeys(Keys.ESCAPE);
       } catch (Exception e) {
           driver.findElement(commentField).click();
       }
    }
}
