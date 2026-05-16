import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.util.List;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class BoostyTest {

    private WebDriver driver;
    private final String url = "https://bookvoed.ru";

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(url);
    }

    @Test
    public void testBookStoreSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1. Ожидаем появление поля ввода поиска (ищем по атрибуту placeholder или имени)
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@placeholder, 'Найти') or @name='q' or contains(@class, 'search')]")
        ));
        Assert.assertTrue(searchField.isDisplayed(), "Поле поиска книг не появилось");

        // 2. Вводим название книги "Java" и нажимаем Enter
        searchField.sendKeys("Java" + Keys.ENTER);

        // 3. Проверяем, что адрес страницы изменился на страницу с результатами поиска
        wait.until(ExpectedConditions.urlContains("search"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("search"), "Переход на страницу поиска не выполнен");
    }

    @Test
    public void testEvents() {
        driver.get("https://www.bookvoed.ru/events");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1. Ожидаем появление поля Узнать подробности
        List<WebElement> knowDetails = driver.findElements(
                By.xpath("//a[contains(@href, '/events/event/')]")
        );
        Assert.assertFalse(knowDetails.isEmpty(), "Кнопа Узнать подробности не нашлась");

        // 2. кликнуть по САМОЙ ПЕРВОЙ кнопке
        knowDetails.get(0).click();

        // 3. Проверяем, что адрес страницы изменился на страницу с мероприятием
        wait.until(ExpectedConditions.urlContains("events"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("events"), "Переход на страницу мероприятия не выполнен");
    }

    @Test
    public void testDiscount() {
        driver.get("https://www.bookvoed.ru/discount");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1. Ожидаем появление поля Найти больше авторов
        List<WebElement> searchLine = driver.findElements(
                By.xpath("//input[contains(@placeholder, 'Найти')]")
        );
        Assert.assertFalse(searchLine.isEmpty(), "Поле Найти больше авторов не нашлась");

        // 2. кликнуть по первому полю поиска
        searchLine.get(0).click();

        // 3. Проверяем, что адрес страницы изменился на страницу с Книги с полки
        wait.until(ExpectedConditions.urlContains("discount"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("discount"), "Переход на страницу Книга с полки не выполнен");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
