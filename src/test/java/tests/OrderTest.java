package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;
import pages.OrderPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    // Параметры для тестов
    private final String name;
    private final String lastName;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String color;
    private final String comment;
    private final String orderButton;


    // Конструктор для параметризации
    public OrderTest(String name, String lastName, String address, String metro, String phone, String date, String color, String comment, String orderButton) {
        this.name = name;
        this.lastName = lastName;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.color = color;
        this.comment = comment;
        this.orderButton = orderButton;
    }

    // 4 теста
    @Parameterized.Parameters(name = "Заказ: {0} {1}, Кнопка: {8}")
    public static Object[][] getTestData() {
        return new Object[][] {
                {"Эмма", "Уотсон","ул. Лесная, 3", "Котельники", "+79112223344", "22.12.2025", "black", "Черная жемчужина - корабль подать за час", "top"},
                {"Эмма", "Уотсон","ул. Лесная, 3", "Котельники", "+79112223344", "22.12.2025", "black", "Черная жемчужина - корабль подать за час", "bottom"},
                {"Гермиона", "Грейнджер", "ул. Хитгейт, 9", "ВДНХ", "+79998887766", "15.12.2025", "grey", "Серая безысходность - пусть хоть гудок будет волшебный", "top"},
                {"Гермиона", "Грейнджер", "ул. Хитгейт, 9", "ВДНХ", "+79998887766", "15.12.2025", "grey", "Серая безысходность - пусть хоть гудок будет волшебный", "bottom"}
        };
    }

    @Before
    public void setup() {
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
    }

    @Test
    public void testOrderScooter() {
        // Выбор кнопки заказа
        if (orderButton.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickDownOrderButton();
        }

        // Заполнение первой страницы - ФИО выдуманы, любые совпадения случайны
        orderPage.fillFirstPage(name, lastName, address, metro, phone);

        // Заполнение второй страницы и подтверждение
        orderPage.completeFullOrder(date, color, comment);

        // Проверка успешного оформления
        assertTrue("Заказ должен быть успешно оформлен", orderPage.isOrderSuccess());
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
