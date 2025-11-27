package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MainPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class FaqTest {
    private WebDriver driver;
    private MainPage mainPage;
    private final int questionNumber;

    public FaqTest(int questionNumber) {
        this.questionNumber = questionNumber;
    }

    @Parameterized.Parameters
    public static Object [][] getQuestionNumbers() {
            return new Object[][] {
                    {1}, {2}, {3}, {4}, {5}, {6}, {7}, {8},
            };
    }

    @Before
    public void setup() {
        driver = new ChromeDriver();
        mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
    }

    @Test
    public void testQuestion() {
        mainPage.clickQuestion(questionNumber);
        assertTrue("Ответ должен быть виден для вопроса " + questionNumber, mainPage.isAnswerVisible(questionNumber));
    }

    @After
    public void teardown(){
        driver.quit();
    }
}
