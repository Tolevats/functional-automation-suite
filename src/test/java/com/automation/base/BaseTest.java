package com.automation.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://the-internet.herokuapp.com";

    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser) {
        // Configurar el driver según el navegador especificado
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            default:
                throw new IllegalArgumentException("Navegador no soportado: " + browser);
        }

        // Configuraciones generales del driver
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        System.out.println("✅ Driver configurado correctamente para: " + browser);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🔥 Driver cerrado correctamente");
        }
    }

    /**
     * Método auxiliar para navegar a una URL
     * @param path - ruta relativa desde BASE_URL
     */
    protected void navigateToPage(String path) {
        String fullUrl = BASE_URL + path;
        driver.get(fullUrl);
        System.out.println("🌐 Navegando a: " + fullUrl);
    }
}
