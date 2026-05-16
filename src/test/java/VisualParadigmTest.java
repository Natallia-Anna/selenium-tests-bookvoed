import org.openqa.selenium.By;
import org.openqa.selenium.Keys; // Обязательно добавьте этот импорт в самый верх!
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class VisualParadigmTest {

    private WebDriver driver;
    private final String url = "https://wikipedia.org";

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
    public void testWikipediaSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Находим поле поиска по имени "search"
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search")));
        Assert.assertTrue(searchInput.isDisplayed(), "Поле поиска не отображается");

        // 2. Вводим слово "Selenium" и сразу отправляем команду нажатия клавиши Enter
        searchInput.sendKeys("Selenium" + Keys.ENTER);

        // 3. Проверяем, что открылась статья и на ней есть главный заголовок h1
        WebElement mainHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
        Assert.assertTrue(mainHeader.isDisplayed(), "Заголовок статьи не загрузился");

        // 4. Убеждаемся, что текст заголовка содержит нужное слово
        Assert.assertTrue(mainHeader.getText().contains("Selenium"), "Открылась неверная статья");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
