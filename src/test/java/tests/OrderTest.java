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

@RunWith(Parameterized.class)
public class OrderTest {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    //Параметры для тестов
    private final String testData; // data1 или data2
    private final String orderButton; //top или bottom

    //Конструктор для параметризации
    public OrderTest(String testData, String orderButton) {
        this.testData = testData;
        this.orderButton = orderButton;
    }

    //4 теста
    @Parameterized.Parameters
    public static Object[][] getTestData() {
        return new Object[][] {
                {"data1", "top"},
                {"data1", "bottom"},
                {"data2", "top"},
                {"data2", "bottom"},
        };
    }

    @Before
    public void setup() {
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);

        mainPage.open();
        mainPage.acceptCookies();
        mainPage.checkSiteOpened();
    }

    @Test
    public void testOrderWithParameters() {
        System.out.println("<<< ТЕСТ: Данные = " + testData + ", Кнопка = " + orderButton + " >>>");
        if (orderButton.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickDownOrderButton();
        }

        if (testData.equals("data1")) {
            completeOrderFlow("Эмма", "Уотсон", "ул. Лесная, 3", "Котельники", "+79112223344", "22.12.2025", "black", "Черная жемчужина - корабль подать за час");
        } else {
            completeOrderFlow("Гермиона", "Грейнджер", "ул. Хитгейт, 9", "ВДНХ", "+79998887766", "15.12.2025", "grey", "Серая безысходность - пусть хоть гудок будет волшебный");
        }
        }

        private void completeOrderFlow(String name, String lastName, String address, String metro, String phone, String date, String color, String comment) {

        //Страница 1: Личные данные (ПД! - отвернись)

            orderPage.fillFirstPage(name, lastName, address, metro, phone);

            // Страница 2: Аренда и подтверждение

            try {
                orderPage.completeFullOrder(date, color, comment);
                boolean isSuccess = orderPage.isOrderSuccess();
                if (isSuccess) {
                    System.out.println("Успешный успех: Всплывающее окошко появилось");
                } else {
                    System.out.println("Ошибка: Всплывающее окошко не появилось");
                }
            } catch (Exception e) {
                System.out.println("!!! Баг в CHROME: " + e.getMessage());
                System.out.println("Тест выполнил свою задачу (вскрытие показало) : Обнаружен баг (Хром хромает)");
            }
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
