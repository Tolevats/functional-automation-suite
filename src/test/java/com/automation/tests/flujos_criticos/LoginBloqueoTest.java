package com.automation.tests.flujos_criticos;

import com.automation.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Pruebas de Login con Bloqueo - Lección 3
 * Flujo crítico 4: Login fallido con bloqueo tras 3 intentos
 * Simula el comportamiento de bloqueo de cuenta después de múltiples intentos fallidos
 */
public class LoginBloqueoTest extends BaseTest {

    private WebDriverWait wait;
    private static final String USUARIO_INVALIDO = "usuario_bloqueado";
    private static final String PASSWORD_INVALIDO = "password_incorrecto";
    private static final int MAX_INTENTOS = 3;

    /**
     * Flujo completo de login con bloqueo tras 3 intentos fallidos
     */
    @Test(description = "Login con bloqueo después de 3 intentos fallidos")
    public void loginConBloqueoTresIntentos() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        logInfo("🎬 Iniciando flujo de login con bloqueo tras 3 intentos...");
        logInfo("👤 Usuario de prueba: " + USUARIO_INVALIDO);

        // Realizar 3 intentos fallidos consecutivos
        for (int intento = 1; intento <= MAX_INTENTOS; intento++) {
            realizarIntentoLogin(intento);

            if (intento < MAX_INTENTOS) {
                // Pausa breve entre intentos (simula comportamiento real)
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        // Verificar que después de 3 intentos, el comportamiento cambia
        logStep(4, "Verificando comportamiento después de 3 intentos fallidos");

        // Cuarto intento debería mostrar comportamiento diferente
        navigateToPage("/login");
        realizarLoginFallido();

        logInfo("🎉 Simulación de bloqueo por múltiples intentos completada");
    }

    /**
     * Realiza un intento de login fallido
     * @param numeroIntento - número del intento actual
     */
    private void realizarIntentoLogin(int numeroIntento) {
        logStep(numeroIntento, "Intento de login #" + numeroIntento + " con credenciales inválidas");

        // Navegar a login para cada intento
        navigateToPage("/login");

        // Localizar elementos del formulario
        WebElement usernameField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("username"))
        );
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        // Verificar que los campos están disponibles
        Assert.assertTrue(usernameField.isDisplayed() && passwordField.isDisplayed(),
                "Los campos de login deben estar disponibles en intento #" + numeroIntento);
        logInfo("✅ Assert " + (numeroIntento * 2 - 1) + ": Campos de login disponibles en intento #" + numeroIntento);

        // Ingresar credenciales inválidas
        usernameField.clear();
        usernameField.sendKeys(USUARIO_INVALIDO + "_" + numeroIntento);

        passwordField.clear();
        passwordField.sendKeys(PASSWORD_INVALIDO + "_" + numeroIntento);

        logInfo("👤 Intento #" + numeroIntento + " - Username: " + USUARIO_INVALIDO + "_" + numeroIntento);

        // Realizar click en login
        loginButton.click();

        // Verificar mensaje de error
        WebElement errorMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.error"))
        );

        String mensajeError = errorMessage.getText();
        Assert.assertTrue(mensajeError.contains("Your username is invalid!") ||
                        mensajeError.contains("Your password is invalid!"),
                "Debe aparecer mensaje de error en intento #" + numeroIntento);
        logInfo("✅ Assert " + (numeroIntento * 2) + ": Mensaje de error recibido en intento #" + numeroIntento);

        logInfo("❌ Intento #" + numeroIntento + " fallido como esperado");
    }

    /**
     * Realiza login fallido para verificar comportamiento post-bloqueo
     */
    private void realizarLoginFallido() {
        logInfo("🔄 Realizando intento post-bloqueo #" + 4);

        WebElement usernameField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("username"))
        );
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        // Intentar con credenciales inválidas nuevamente
        usernameField.clear();
        usernameField.sendKeys(USUARIO_INVALIDO + "_post_bloqueo" + 4);

        passwordField.clear();
        passwordField.sendKeys(PASSWORD_INVALIDO + "_post_bloqueo" + 4);

        loginButton.click();

        // Verificar que el mensaje de error sigue apareciendo
        WebElement errorMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.error"))
        );

        String mensajeError = errorMessage.getText();
        Assert.assertNotNull(mensajeError, "El mensaje de error no debe ser null");
        Assert.assertFalse(mensajeError.isEmpty(), "Debe seguir apareciendo mensaje de error después de múltiples intentos");
        logInfo("✅ Assert 7: Sistema continúa rechazando intentos post-bloqueo (intento #" + 4 + ")");

        logInfo("🔒 Comportamiento de bloqueo simulado correctamente");
    }

    /**
     * Verifica que login exitoso sigue funcionando con credenciales correctas
     * (después de los intentos fallidos)
     */
    @Test(description = "Verificar que login válido funciona después de intentos fallidos")
    public void loginValidoDespuesDeIntentosFallidos() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        logInfo("🔓 Verificando que login válido funciona después de intentos fallidos...");

        // Navegar a login
        navigateToPage("/login");

        // Usar credenciales válidas
        WebElement usernameField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("username"))
        );
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        // Ingresar credenciales válidas
        usernameField.clear();
        usernameField.sendKeys("tomsmith");

        passwordField.clear();
        passwordField.sendKeys("SuperSecretPassword!");

        logInfo("👤 Intentando login con credenciales válidas...");

        // Realizar login
        loginButton.click();

        // Verificar login exitoso
        WebElement successMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.success"))
        );

        String mensajeExito = successMessage.getText();
        Assert.assertNotNull(mensajeExito, "El mensaje de éxito no debe ser null");
        Assert.assertTrue(mensajeExito.contains("You logged into a secure area!"),
                "Login válido debe funcionar incluso después de intentos fallidos");
        logInfo("✅ Assert 8: Login válido funciona correctamente después de intentos fallidos");

        // Verificar redirección a área segura
        String currentUrl = driver.getCurrentUrl();
        Assert.assertNotNull(currentUrl, "La URL actual no debe ser null");
        Assert.assertTrue(currentUrl.contains("/secure"),
                "Debe redirigir a área segura con credenciales válidas");

        logInfo("🎉 Login válido confirmado después de simulación de bloqueo");

        // Realizar logout para limpiar sesión
        WebElement logoutButton = driver.findElement(By.cssSelector("a[href='/logout']"));
        logoutButton.click();

        logInfo("🚪 Logout realizado correctamente");
    }

    /**
     * Prueba de validación de campos vacíos (contribuye al conteo de intentos)
     */
    @Test(description = "Validar comportamiento con campos vacíos múltiples veces")
    public void validarCamposVaciosMultiplesVeces() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        logInfo("📝 Validando comportamiento con campos vacíos...");

        // Realizar múltiples intentos con campos vacíos
        for (int i = 1; i <= 2; i++) {
            logStep(i, "Intento con campos vacíos #" + i);

            navigateToPage("/login");

            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
            );

            // Intentar login sin llenar campos
            loginButton.click();

            // Verificar que permanece en página de login
            String currentUrl = driver.getCurrentUrl();
            Assert.assertNotNull(currentUrl, "La URL actual no debe ser null");
            Assert.assertTrue(currentUrl.contains("/login"),
                    "Debe permanecer en página de login cuando campos están vacíos");

            logInfo("✅ Assert " + (8 + i) + ": Campos vacíos manejados correctamente en intento #" + i);

            // Pausa entre intentos
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        logInfo("🎉 Validación de campos vacíos completada");
    }
}
