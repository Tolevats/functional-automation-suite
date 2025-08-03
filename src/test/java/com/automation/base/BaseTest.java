package com.automation.base;

import com.automation.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestResult;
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
        System.out.println("🔧 Configurando " + browser + " con Selenium Manager nativo...");
        // Configurar el driver según el navegador especificado
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-web-security");
                chromeOptions.addArguments("--disable-features=VizDisplayCompositor");
                chromeOptions.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--width=1280");
                firefoxOptions.addArguments("--height=720");
                driver = new FirefoxDriver(firefoxOptions);
                break;
            default:
                throw new IllegalArgumentException("Navegador no soportado: " + browser +
                        ". Navegadores soportados: chrome, firefox");
        }

        // Configuraciones generales del driver
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));

        System.out.println("✅ Driver configurado correctamente para: " + browser);
        System.out.println("🌐 URL base: " + BASE_URL);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            // Capturar screenshot si el test falló
            if (result.getStatus() == ITestResult.FAILURE) {
                String testName = result.getMethod().getMethodName();
                String errorMessage = result.getThrowable().getMessage();
                ScreenshotUtils.captureErrorScreenshot(driver, testName, errorMessage);
            }

            driver.quit();
            System.out.println("🔥 Driver cerrado correctamente");
        }
    }

    /**
     * Método auxiliar para navegar a una URL
     */
    protected void navigateToPage(String path) {
        String fullUrl = BASE_URL + path;
        driver.get(fullUrl);
        System.out.println("🌐 Navegando a: " + fullUrl);

        // Pausa para asegurar carga completa
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Método auxiliar para obtener el nombre del navegador actual
     * @return nombre del navegador
     */
    protected String getBrowserName() {
        return driver.getClass().getSimpleName().replace("Driver", "");
    }

    /**
     * Método auxiliar para logging de información del test
     * @param message - mensaje a mostrar
     */
    protected void logInfo(String message) {
        System.out.println("ℹ️ [" + getBrowserName() + "] " + message);
    }

    /**
     * Método auxiliar para logging de pasos del test
     * @param step - paso del test
     * @param description - descripción del paso
     */
    protected void logStep(int step, String description) {
        System.out.println("📋 [" + getBrowserName() + "] Paso " + step + ": " + description);
    }
}
