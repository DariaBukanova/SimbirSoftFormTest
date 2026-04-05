package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.FormPage;

@Listeners({io.qameta.allure.testng.AllureTestNg.class, AllureListener.class})
@Epic("Тестирование формы")
@Feature("Заполнение формы")
public class FormTest {
    WebDriver driver;
    FormPage formPage;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, java.util.concurrent.TimeUnit.SECONDS);
        driver.get("https://practice-automation.com/form-fields/");
        formPage = new FormPage(driver);
    }

    @Test
    @Story("Позитивный сценарий заполнения формы")
    @Description("Тест проверяет успешное заполнение всех полей формы и получение alert 'Message received!'")
    public void fillFormTest() {
        formPage.enterName("Алиса в стране SDET")
                .enterPassword("bimbounitazz")
                .selectMilk()
                .selectCoffee()
                .selectYellowColor()
                .selectAutomationOption("Yes")
                .enterEmail("alica@bimbo.com")
                .fillMessageWithToolsInfo()
                .clickSubmit();

        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "Message received!");
    }

    @Test
    @Story("Негативный сценарий заполнения формы")
    @Description("Тест проверяет обязательное заполнение поля Name")
    public void fillFormTestWrongUsername() {
        formPage.enterName("")
                .enterPassword("password123")
                .selectMilk()
                .selectCoffee()
                .selectYellowColor()
                .selectAutomationOption("Yes")
                .enterEmail("test@example.com")
                .fillMessageWithToolsInfo()
                .clickSubmit();

        try {
            driver.switchTo().alert();
            Assert.fail("Alert появился, но не должен был, так как поле Name пустое");
        } catch (org.openqa.selenium.NoAlertPresentException e) {
            System.out.println("Alert не появился, как и ожидалось");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

