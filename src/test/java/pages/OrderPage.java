package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {
    private WebDriver driver;

    //Локаторы для первой страницы заказа

    private By nameField = By.xpath("//input[@placeholder='* Имя']");
    private By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[text()='Далее']");

    //Локаторы для второй страницы заказа

    private By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriodField = By.xpath("//div[text()='* Срок аренды']");
    private By rentalOption = By.xpath("//div[text()='трое суток']");
    private By blackColorCheckbox = By.id("black");
    private By greyColorCheckbox = By.id("grey");
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By finalOrderButton = By.xpath("//button[text()='Заказать' and @class='Button_Button__ra12g Button_Middle__1CSJM']");

    //Локаторы для всплывающего окна подтверждения

    private By confirmButton = By.xpath("//button[text()='Да']");
    private By successPopup = By.xpath("//div[contains(@class, 'Order_ModalHeader')]");

    //Конструктор
    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    //Метод для ввода имени
public void enterName(String name) {
    driver.findElement(nameField).sendKeys(name);
    System.out.println("Ввели имя: " + name);
}

//Метод для ввода фамилии
public void enterLastName(String lastName) {
    driver.findElement(lastNameField).sendKeys(lastName);
    System.out.println("Ввели фамилию: " + lastName);
}

//Метод для ввода адреса
public void enterAddress(String address) {
    driver.findElement(addressField).sendKeys(address);
    System.out.println("Ввели адрес: " + address);
}

//Метод для выбора станции метро
public void enterMetroStation(String metro) {
    driver.findElement(metroField).click();
    driver.findElement(metroField).sendKeys(metro);

    By stationOption = By.xpath("//div[text()='" + metro + "']");
    new WebDriverWait(driver, Duration.ofSeconds(5))
            .until(ExpectedConditions.elementToBeClickable(stationOption));
    driver.findElement(stationOption).click();
    System.out.println("Выбрали станцию метро: " + metro);
}

//Метод для ввода телефона
public void enterPhone(String phone) {
    driver.findElement(phoneField).sendKeys(phone);
    System.out.println("Ввели телефон: " + phone);
}

//Метод для нажатия кнопки Далее
public void clickNextButton() {
    driver.findElement(nextButton).click();
    System.out.println("Нажали кнопку <Далее>");
}

//Метод для заполнения всей первой страницы заказа
public void fillFirstPage(String name, String lastName, String address, String metro, String phone) {
    enterName(name);
    enterLastName(lastName);
    enterAddress(address);
    enterMetroStation(metro);
    enterPhone(phone);
    clickNextButton();
}

//Методы для второй страницы заказа
public void enterDeliveryDate(String date) {
        driver.findElement(dateField).sendKeys(date);
        System.out.println("Ввели дату доставки: " + date);
    }

    public void selectRentalPeriod() {
        driver.findElement(rentalPeriodField).click();
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(rentalOption));
        driver.findElement(rentalOption).click();
        System.out.println("Выбрали срок аренды: трое суток");
    }

    public void selectColor(String color) {
        if (color.equals("black")) {
            driver.findElement(blackColorCheckbox).click();
            System.out.println("Выбрали цвет - черный жемчуг");
        } else if (color.equals("grey")) {
            driver.findElement(greyColorCheckbox).click();
            System.out.println("Выбрали цвет - серая безысходность");
        }
    }

    public void enterComment(String comment) {
        driver.findElement(commentField).sendKeys(comment);
        System.out.println("Ввели комментарий: " + comment);
    }

    public void clickFinalOrderButton() {
        driver.findElement(finalOrderButton).click();
        System.out.println("Нажали финальную кнопку <Заказать>");
    }

    //Методы для подтверждения заказа (оба-ба багус патронус)
    public void confirmOrder() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(confirmButton));
            driver.findElement(confirmButton).click();
            System.out.println("Подтвердили заказ - нажали <Да>");
        } catch (Exception e) {
            System.out.println("Баг: Кнопка <ДА> не кликается" + e.getMessage()); // БАГ - АКЦИО
            throw e;
        }
    }

    //Метод для проверки успешного оформления заказа
    public boolean isOrderSuccess() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.visibilityOfElementLocated(successPopup));
            String message = driver.findElement(successPopup).getText();
            System.out.println("Всплывающее окно: " + message);
            return message.contains("Заказ оформлен");
        } catch (Exception e) {
            System.out.println("Всплывающее окно не появилось");
            return false;
        }
    }

    //Метод для оформления полного заказа
    public void completeFullOrder(String date, String color, String comment) {
        enterDeliveryDate(date);
        selectRentalPeriod();
        selectColor(color);
        enterComment(comment);
        clickFinalOrderButton();
        confirmOrder();
    }
}
