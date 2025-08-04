package com.automation.tests.data_provider;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.pages.RegisterPage;
import com.automation.utils.CSVDataProvider;
import com.automation.utils.ScreenshotUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Pruebas con múltiples datos
 * Objetivo: Parametrizar pruebas usando datos externos
 */

public class DataProviderTest extends BaseTest {

    private LoginPage loginPage;
    private RegisterPage registerPage;

    // Se inicializan las páginas una vez antes de cada método
    // para evitar crearlas múltiples veces dentro del propio test
    @BeforeMethod
    public void pageSetup() {
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
    }
    /**
     * DataProvider lee directamente desde archivo CSV
     */
    @DataProvider(name = "loginDataFromCSV")
    public Object[][] getLoginDataFromCSV() {
        logInfo("📊 Cargando datos desde 'data/login_data.csv'...");
        return CSVDataProvider.readCSVData("data/login_data.csv");
    }

    /**
     * DataProvider lee directamente desde el archivo CSV de registro
     */
    @DataProvider(name = "registrationDataFromCSV")
    public Object[][] getRegistrationDataFromCSV() {
        logInfo("📊 Cargando datos desde 'data/registration_data.csv'...");
        return CSVDataProvider.readCSVData("data/registration_data.csv");
    }

    /**
     * Test de login usando DataProvider que lee del archivo CSV
     */
    @Test(dataProvider = "loginDataFromCSV", description = "Login con múltiples combinaciones de datos desde CSV")
    public void loginWithDataFromCSV(String username, String password, boolean shouldSucceed, String description) {
        logInfo("🔐 Ejecutando caso de login desde CSV: " + description);
        logInfo("👤 Credenciales: " + username + " / " + "*".repeat(password.length()));

        logStep(1, "Navegando a página de login");
        loginPage.navigateToLogin();

        logStep(2, "Realizando login con datos de CSV");
        loginPage.performLogin(username, password);

        logStep(3, "Verificando resultado esperado");
        if (shouldSucceed) {
            Assert.assertTrue(loginPage.isLoginSuccessful(), "Login debe ser exitoso para: " + description);
            logInfo("✅ Login exitoso verificado para: " + description);
            loginPage.performLogout();
            // Capturar screenshot de éxito
            ScreenshotUtils.captureScreenshot(driver,
                    "login_exitoso_" + username.replaceAll("[^a-zA-Z0-9]", "_"));
        } else {
            Assert.assertTrue(loginPage.isLoginFailed(), "Login debe fallar para: " + description);
            logInfo("✅ Login fallido verificado para: " + description);
            // Capturar screenshot de error
            ScreenshotUtils.captureErrorScreenshot(driver,
                    "login_fallido_" + username.replaceAll("[^a-zA-Z0-9]", "_"),
                    "Login failed: " + description);
        }
        logInfo("🎉 Caso de login desde CSV completado: " + description);
    }

    /**
     * Test de registro que usa el DataProvider del archivo CSV
     */
    @Test(dataProvider = "registrationDataFromCSV", description = "Registro con múltiples combinaciones de datos desde CSV")
    public void registrationWithDataFromCSV(String email, String password, String confirmPassword,
                                            String age, String country, boolean acceptTerms,
                                            boolean shouldSucceed, String description) {
        logInfo("📝 Ejecutando caso de registro desde CSV: " + description);
        logInfo("📧 Datos: " + email + " / Edad: " + age + " / País: " + country + " / Términos: " + acceptTerms);

        registerPage = new RegisterPage(driver);

        logStep(1, "Realizando registro con datos: " + description);
        boolean registroExitoso = registerPage.performCompleteRegistration(
                email, password, confirmPassword, age, country, acceptTerms
        );

        logStep(2, "Verificando resultado esperado para registro");
        if (shouldSucceed) {
            Assert.assertTrue(registroExitoso,
                    "Registro debe ser exitoso para: " + description);
            logInfo("✅ Registro exitoso verificado para: " + description);

            // Capturar screenshot de éxito
            ScreenshotUtils.captureScreenshot(driver,
                    "registro_exitoso_" + email.replaceAll("[^a-zA-Z0-9]", "_"));
        } else {
            Assert.assertFalse(registroExitoso,
                    "Registro debe fallar para: " + description);
            logInfo("✅ Registro fallido verificado para: " + description);

            // Capturar screenshot de error
            ScreenshotUtils.captureErrorScreenshot(driver,
                    "registro_fallido_" + email.replaceAll("[^a-zA-Z0-9]", "_"),
                    "Registration failed: " + description);
        }

        logInfo("🎉 Caso de registro completado: " + description);
    }
}