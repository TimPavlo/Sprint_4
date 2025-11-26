package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

public class FaqTest {
    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
        mainPage.checkSiteOpened();
    }

    @Test
    public void testQuestion1() {
        System.out.println("<<<Тестируем первый вопрос>>>");
        mainPage.clickQuestion(1);
        mainPage.checkAnswerVisible(1);
    }

    @Test
    public void testQuestion2() {
        System.out.println("<<<Тестируем второй вопрос>>>");
        mainPage.clickQuestion(2);
        mainPage.checkAnswerVisible(2);
    }

    @Test
    public void testQuestion3() {
        System.out.println("<<<Тестируем третий вопрос>>>");
        mainPage.clickQuestion(3);
        mainPage.checkAnswerVisible(3);
    }

    @Test
    public void testQuestion4() {
        System.out.println("<<<Тестируем четвертый вопрос>>>");
        mainPage.clickQuestion(4);
        mainPage.checkAnswerVisible(4);
    }

    @Test
    public void testQuestion5() {
        System.out.println("<<<Тестируем пятый вопрос>>>");
        mainPage.clickQuestion(5);
        mainPage.checkAnswerVisible(5);
    }

    @Test
    public void testQuestion6() {
        System.out.println("<<<Тестируем шестой вопрос>>>");
        mainPage.clickQuestion(6);
        mainPage.checkAnswerVisible(6);
    }

    @Test
    public void testQuestion7() {
        System.out.println("<<<Тестируем седьмой вопрос>>>");
        mainPage.clickQuestion(7);
        mainPage.checkAnswerVisible(7);
    }

    @Test
    public void testQuestion8() {
        System.out.println("<<<Тестируем восьмой вопрос>>>");
        mainPage.clickQuestion(8);
        mainPage.checkAnswerVisible(8);
    }

    @After
    public void teardown(){
        driver.quit();
    }
}
