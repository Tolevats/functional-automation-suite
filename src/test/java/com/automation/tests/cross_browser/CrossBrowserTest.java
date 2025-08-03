package com.automation.tests.cross_browser;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.utils.ScreenshotUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Ejecución Cross-Browser
 * Objetivo: Ejecutar las pruebas en distintos navegadores
 * Métricas: 2 ejecuciones completas, una en cada navegador
 */

public class CrossBrowserTest extends BaseTest {

    private LoginPage loginPage;

    /**
     * Test básico de compatibilidad del navegador
     */
    @Test(description = "Verificar compatibilidad básica del navegador")
    public void verificarCompatibilidadNavegador() {
        String browserName = getBrowserName();
        logInfo("🌐 Iniciando test de compatibilidad para: " + browserName);

        logStep(1, "Verificando capacidades básicas del navegador");

        // Verificar que el driver está funcionando
        Assert.assertNotNull(driver, "Driver no debe ser null");
        logInfo("✅ Assert 1: Driver inicializado correctamente");

        // Navegar a página base
        navigateToPage("/");

        // Verificar título de la página
        String title = driver.getTitle();
        Assert.assertNotNull(title, "Título no debe ser null");
        Assert.assertEquals(title, "The Internet", "Título debe ser 'The Internet'");
        logInfo("✅ Assert 2-3: Título de página correcto en " + browserName);

        // Verificar URL actual
        String currentUrl = driver.getCurrentUrl();
        Assert.assertNotNull(currentUrl, "URL actual no debe ser null");
        Assert.assertTrue(currentUrl.contains("the-internet.herokuapp.com"),
                "URL debe contener el dominio correcto");
        logInfo("✅ Assert 4-5: URL correcta en " + browserName);

        // Capturar screenshot para evidencia
        ScreenshotUtils.captureScreenshot(driver, "compatibilidad_" + browserName.toLowerCase());

        logInfo("🎉 Test de compatibilidad completado para: " + browserName);
    }

    /**
     * Test de login cross-browser
     */
    @Test(description = "Login exitoso en múltiples navegadores")
    public void loginCrossBrowser() {
        String browserName = getBrowserName();
        logInfo("🔐 Iniciando test de login cross-browser en: " + browserName);

        // Inicializar página de login
        loginPage = new LoginPage(driver);

        logStep(1, "Navegando a página de login en " + browserName);
        loginPage.navigateToLogin();

        // Verificar elementos del formulario
        Assert.assertTrue(loginPage.isUsernameFieldVisible(),
                "Campo username debe estar visible en " + browserName);
        Assert.assertTrue(loginPage.isPasswordFieldVisible(),
                "Campo password debe estar visible en " + browserName);
        logInfo("✅ Assert 6-7: Formulario de login visible en " + browserName);

        logStep(2, "Realizando login con credenciales válidas en " + browserName);
        loginPage.performLogin("tomsmith", "SuperSecretPassword!");

        logStep(3, "Verificando login exitoso en " + browserName);
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login debe ser exitoso en " + browserName);
        Assert.assertTrue(loginPage.isInSecureArea(),
                "Debe estar en área segura en " + browserName);
        logInfo("✅ Assert 8-9: Login exitoso verificado en " + browserName);

        // Capturar screenshot del login exitoso
        ScreenshotUtils.captureScreenshot(driver, "login_exitoso_" + browserName.toLowerCase());

        logStep(4, "Realizando logout en " + browserName);
        loginPage.performLogout();
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Debe regresar a página de login en " + browserName);
        logInfo("✅ Assert 10: Logout completado en " + browserName);

        logInfo("🎉 Test de login cross-browser completado para: " + browserName);
    }

    /**
     * Test de elementos interactivos cross-browser
     */
    @Test(description = "Elementos interactivos en múltiples navegadores")
    public void elementosInteractivosCrossBrowser() {
        String browserName = getBrowserName();
        logInfo("🖱️ Iniciando test de elementos interactivos en: " + browserName);

        logStep(1, "Probando checkboxes en " + browserName);
        navigateToPage("/checkboxes");

        // Verificar checkboxes funcionan
        var checkboxes = driver.findElements(org.openqa.selenium.By.cssSelector("input[type='checkbox']"));
        Assert.assertFalse(checkboxes.isEmpty(),
                "Deben existir checkboxes en " + browserName);

        // Interactuar con primer checkbox
        boolean initialState = checkboxes.getFirst().isSelected();
        checkboxes.getFirst().click();
        boolean newState = checkboxes.getFirst().isSelected();
        Assert.assertNotEquals(initialState, newState,
                "Estado del checkbox debe cambiar en " + browserName);
        logInfo("✅ Assert 11-12: Checkboxes funcionan correctamente en " + browserName);

        logStep(2, "Probando dropdown en " + browserName);
        navigateToPage("/dropdown");

        var dropdown = driver.findElement(org.openqa.selenium.By.id("dropdown"));
        Assert.assertTrue(dropdown.isDisplayed(),
                "Dropdown debe estar visible en " + browserName);

        var select = new org.openqa.selenium.support.ui.Select(dropdown);
        select.selectByIndex(1);
        String selectedOption = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedOption, "Option 1",
                "Opción seleccionada debe ser 'Option 1' en " + browserName);
        logInfo("✅ Assert 13-14: Dropdown funciona correctamente en " + browserName);

        logStep(3, "Probando JavaScript alerts en " + browserName);
        navigateToPage("/javascript_alerts");

        var alertButton = driver.findElement(org.openqa.selenium.By.xpath("//button[contains(text(),'Click for JS Alert')]"));
        alertButton.click();

        // Manejar alert
        var wait = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent());

        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "I am a JS Alert",
                "Texto del alert debe ser correcto en " + browserName);
        driver.switchTo().alert().accept();
        logInfo("✅ Assert 15: JavaScript alerts funcionan en " + browserName);

        // Capturar screenshot de elementos interactivos
        ScreenshotUtils.captureScreenshot(driver, "elementos_interactivos_" + browserName.toLowerCase());

        logInfo("🎉 Test de elementos interactivos completado para: " + browserName);
    }

    /**
     * Test de rendimiento básico cross-browser
     */
    @Test(description = "Rendimiento básico en múltiples navegadores")
    public void rendimientoCrossBrowser() {
        String browserName = getBrowserName();
        logInfo("⏱️ Iniciando test de rendimiento en: " + browserName);

        logStep(1, "Midiendo tiempo de navegación en " + browserName);
        long startTime = System.currentTimeMillis();

        navigateToPage("/slow");

        long endTime = System.currentTimeMillis();
        long loadTime = endTime - startTime;

        logInfo("📊 Tiempo de carga en " + browserName + ": " + loadTime + "ms");

        // Verificar que la página se cargó (timeout generoso para página lenta)
        Assert.assertTrue(loadTime < 30000,
                "Página debe cargar en menos de 30 segundos en " + browserName);
        logInfo("✅ Assert 16: Tiempo de carga aceptable en " + browserName);

        logStep(2, "Verificando elementos después de carga lenta en " + browserName);
        var bodyElement = driver.findElement(org.openqa.selenium.By.tagName("body"));
        Assert.assertTrue(bodyElement.isDisplayed(),
                "Página debe estar completamente cargada en " + browserName);
        logInfo("✅ Assert 17: Página cargada completamente en " + browserName);

        // Capturar screenshot del rendimiento
        ScreenshotUtils.captureScreenshot(driver, "rendimiento_" + browserName.toLowerCase());

        logInfo("🎉 Test de rendimiento completado para: " + browserName + " (Tiempo: " + loadTime + "ms)");
    }

    /**
     * Test de responsive design básico
     */
    @Test(description = "Responsive design básico en múltiples navegadores")
    public void responsiveDesignCrossBrowser() {
        String browserName = getBrowserName();
        logInfo("📱 Iniciando test de responsive design en: " + browserName);

        navigateToPage("/");

        logStep(1, "Probando tamaño de ventana estándar en " + browserName);
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));

        var links = driver.findElements(org.openqa.selenium.By.tagName("a"));
        int linksFullScreen = links.size();
        Assert.assertTrue(linksFullScreen > 0,
                "Deben existir links en pantalla completa en " + browserName);
        logInfo("✅ Assert 18: " + linksFullScreen + " links encontrados en pantalla completa en " + browserName);

        logStep(2, "Probando tamaño de ventana móvil en " + browserName);
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 667));

        // Esperar a que se ajuste el layout
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        var linksMobile = driver.findElements(org.openqa.selenium.By.tagName("a"));
        Assert.assertFalse(linksMobile.isEmpty(), "Deben existir links en vista móvil en " + browserName);
        logInfo("✅ Assert 19: " + linksMobile.size() + " links encontrados en vista móvil en " + browserName);

        logStep(3, "Restaurando tamaño de ventana en " + browserName);
        driver.manage().window().maximize();

        // Capturar screenshot del responsive design
        ScreenshotUtils.captureScreenshot(driver, "responsive_" + browserName.toLowerCase());

        logInfo("🎉 Test de responsive design completado para: " + browserName);
    }

    /**
     * Test de funcionalidad específica del navegador
     */
    @Test(description = "Funcionalidades específicas del navegador")
    public void funcionalidadesEspecificasNavegador() {
        String browserName = getBrowserName();
        logInfo("🔧 Iniciando test de funcionalidades específicas para: " + browserName);

        navigateToPage("/");

        logStep(1, "Verificando capacidades del navegador: " + browserName);

        // Verificar JavaScript está habilitado
        Boolean jsEnabled = (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return typeof window !== 'undefined'");
        Assert.assertEquals(jsEnabled, Boolean.TRUE, "JavaScript debe estar habilitado en " + browserName);
        logInfo("✅ Assert 20: JavaScript habilitado en " + browserName);

        // Verificar cookies están habilitadas
        driver.manage().addCookie(new org.openqa.selenium.Cookie("test_cookie", "test_value"));
        org.openqa.selenium.Cookie retrievedCookie = driver.manage().getCookieNamed("test_cookie");
        Assert.assertNotNull(retrievedCookie, "Cookies deben estar habilitadas en " + browserName);
        Assert.assertEquals(retrievedCookie.getValue(), "test_value",
                "Valor de cookie debe ser correcto en " + browserName);
        logInfo("✅ Assert 21-22: Cookies funcionan correctamente en " + browserName);

        // Limpiar cookie de prueba
        driver.manage().deleteCookie(retrievedCookie);

        logStep(2, "Probando ejecución de JavaScript en " + browserName);
        Object result = ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return navigator.userAgent");
        Assert.assertNotNull(result, "JavaScript debe ejecutarse en " + browserName);
        String userAgent = result.toString();
        logInfo("📊 User Agent en " + browserName + ": " + userAgent);

        // Verificar que el user agent corresponde al navegador
        if (browserName.toLowerCase().contains("chrome")) {
            Assert.assertTrue(userAgent.toLowerCase().contains("chrome"),
                    "User Agent debe contener 'chrome' para Chrome");
        } else if (browserName.toLowerCase().contains("firefox")) {
            Assert.assertTrue(userAgent.toLowerCase().contains("firefox"),
                    "User Agent debe contener 'firefox' para Firefox");
        }
        logInfo("✅ Assert 23: User Agent corresponde al navegador " + browserName);

        // Capturar screenshot de funcionalidades específicas
        ScreenshotUtils.captureScreenshot(driver, "funcionalidades_" + browserName.toLowerCase());

        logInfo("🎉 Test de funcionalidades específicas completado para: " + browserName);
    }

    /**
     * Test integrado que combina múltiples funcionalidades
     * Simulación de un flujo de usuario real en diferentes navegadores
     */
    @Test(description = "Flujo integrado cross-browser")
    public void flujoIntegradoCrossBrowser() {
        String browserName = getBrowserName();
        logInfo("🎭 Iniciando flujo integrado en: " + browserName);

        loginPage = new LoginPage(driver);

        logStep(1, "Flujo completo: Navegación → Login → Logout en " + browserName);

        // Parte 1: Navegación inicial
        navigateToPage("/");
        String homeTitle = driver.getTitle();
        Assert.assertEquals(homeTitle, "The Internet",
                "Título de inicio debe ser correcto en " + browserName);

        // Parte 2: Login
        loginPage.navigateToLogin();
        loginPage.performLogin("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login debe ser exitoso en flujo integrado en " + browserName);

        // Parte 3: Navegación en área segura
        Assert.assertTrue(loginPage.isInSecureArea(),
                "Debe estar en área segura en " + browserName);

        // Parte 4: Logout
        loginPage.performLogout();
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Debe regresar a login después de logout en " + browserName);

        logInfo("✅ Assert 24-27: Flujo integrado completado exitosamente en " + browserName);

        // Capturar screenshot final del flujo
        ScreenshotUtils.captureScreenshot(driver, "flujo_integrado_" + browserName.toLowerCase());

        logInfo("🎉 Flujo integrado cross-browser completado para: " + browserName);
        logInfo("📊 Total de asserts ejecutados: 27 para " + browserName);
    }

    /**
     * Test de limpieza y verificación final
     */
    @Test(description = "Limpieza y verificación final", dependsOnMethods = {"flujoIntegradoCrossBrowser"})
    public void limpiezaFinalNavegador() {
        String browserName = getBrowserName();
        logInfo("🧹 Iniciando limpieza final para: " + browserName);

        // Limpiar cookies
        driver.manage().deleteAllCookies();

        // Navegar a página inicial
        navigateToPage("/");

        // Verificar estado limpio
        String finalUrl = driver.getCurrentUrl();
        Assert.assertNotNull(finalUrl);
        Assert.assertTrue(finalUrl.contains("the-internet.herokuapp.com"),
                "URL final debe ser la página principal en " + browserName);

        var cookies = driver.manage().getCookies();
        logInfo("📊 Cookies restantes en " + browserName + ": " + cookies.size());

        // Capturar screenshot de estado final
        ScreenshotUtils.captureScreenshot(driver, "estado_final_" + browserName.toLowerCase());

        logInfo("✅ Assert 28: Estado final limpio verificado para " + browserName);
        logInfo("🎉 Limpieza final completada para: " + browserName);
        logInfo("🏁 ¡Todos los tests cross-browser completados para " + browserName + "!");
    }
}
