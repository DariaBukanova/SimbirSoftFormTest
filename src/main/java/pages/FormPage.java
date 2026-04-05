package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import utils.WaitHelper;

import java.util.List;

public class FormPage {
    WebDriver driver;

    @FindBy(id = "name-input")
    WebElement nameField;

    @FindBy(css = "input[type='password']")
    WebElement passwordField;

    @FindBy(xpath = "//input[@id='drink2']")   // Milk
            WebElement milkCheckbox;
    @FindBy(xpath = "//input[@id='drink3']")   // Coffee
    WebElement coffeeCheckbox;

    @FindBy(css = "input[value='Yellow']")
    WebElement yellowRadio;

    @FindBy(id = "automation")
    WebElement automationSelect;

    @FindBy(id = "email")
    WebElement emailField;

    @FindBy(id = "message")
    WebElement messageField;

    @FindBy(id = "submit-btn")
    WebElement submitButton;

    private WaitHelper waitHelper;

    public FormPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.waitHelper = new WaitHelper(driver);
    }

    @Step("Вводим имя: {name}")
    public FormPage enterName(String name) {
        waitHelper.waitForVisibility(nameField);
        nameField.sendKeys(name);
        return this;
    }

    @Step("Вводим пароль")
    public FormPage enterPassword(String password) {
        waitHelper.waitForVisibility(passwordField);
        passwordField.sendKeys(password);
        return this;
    }

    @Step("Выбираем напиток: Milk")
    public FormPage selectMilk() {
        waitHelper.scrollAndWaitForClickable(milkCheckbox);
        if (!milkCheckbox.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", milkCheckbox);
        }
        return this;
    }

    @Step("Выбираем напиток: Coffee")
    public FormPage selectCoffee() {
        waitHelper.scrollAndWaitForClickable(coffeeCheckbox);
        if (!coffeeCheckbox.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", coffeeCheckbox);
        }
        return this;
    }

    @Step("Вводим email: {email}")
    public FormPage enterEmail(String email) {
        waitHelper.waitForVisibility(emailField);
        emailField.sendKeys(email);
        return this;
    }

    @Step("Выбираем цвет: Yellow")
    public FormPage selectYellowColor() {
        waitHelper.scrollAndWaitForClickable(yellowRadio);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yellowRadio);
        return this;
    }

    @Step("Выбираем вариант в 'Do you like automation?': {optionText}")
    public FormPage selectAutomationOption(String optionText) {
        waitHelper.scrollAndWaitForClickable(automationSelect);
        Select select = new Select(automationSelect);
        select.selectByVisibleText(optionText);
        return this;
    }

    @Step("Заполняем поле Message: подсчитываем инструменты и находим самый длинный")
    public FormPage fillMessageWithToolsInfo() {
        waitHelper.scrollAndWaitForVisibility(messageField);

        List<WebElement> tools = driver.findElements(By.xpath("//label[text()='Automation tools']/following-sibling::ul/li"));
        String longestTool = "";

        for (WebElement tool : tools) {
            String toolName = tool.getText();
            if (toolName.length() > longestTool.length()) {
                longestTool = toolName;
            }
        }

        String messageText = longestTool;
        messageField.sendKeys(messageText);
        return this;
    }

    @Step("Нажимаем кнопку Submit")
    public void clickSubmit() {
        waitHelper.scrollAndWaitForClickable(submitButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitButton);
    }
}