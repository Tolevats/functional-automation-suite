package com.automation.tests.selenium_ide;

import com.automation.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

/**
 * Prueba de Login Exitoso - Exportada desde Selenium IDE y optimizada
 * Lección 2: Prototipado con Selenium IDE
 */
public class LoginExitosoTest extends BaseTest {
    private WebDriverWait wait;

    /**
     * Flujo completo de login exitoso
     * Basado en grabación con Selenium IDE
     */
    @Test(description = "Login exitoso con credenciales válidas")
    public void loginExitoso() {
        // Inicializar WebDriverWait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("🎬 Iniciando flujo de login exitoso...");

        // Paso 1: Navegar a la página de login
        navigateToPage("/login");
        System.out.println("📍 Navegando a página de login");

        // Paso 2: Localizar elementos del formulario
        WebElement usernameField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("username"))
        );
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        System.out.println("🔍 Elementos del formulario localizados");

        // Paso 3: Ingresar credenciales válidas
        usernameField.clear();
        usernameField.sendKeys("tomsmith");
        System.out.println("👤 Username ingresado: tomsmith");

        passwordField.clear();
        passwordField.sendKeys("SuperSecretPassword!");
        System.out.println("🔐 Password ingresado");

        // Paso 4: Hacer clic en Login
        loginButton.click();
        System.out.println("🖱️ Clic en botón Login");

        // Paso 5: Verificar login exitoso
        WebElement successMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.success"))
        );

        String mensajeExito = successMessage.getText();
        System.out.println("📋 Mensaje recibido: " + mensajeExito);

        // Validaciones
        Assert.assertTrue(mensajeExito.contains("You logged into a secure area!"),
                "El mensaje de éxito no es el esperado");

        Assert.assertTrue(driver.getCurrentUrl().contains("/secure"),
                "No se redirigió a la página segura");

        System.out.println("✅ Login exitoso validado correctamente");

        // Paso 6: Realizar logout
        WebElement logoutButton = driver.findElement(By.cssSelector("a[href='/logout']"));
        logoutButton.click();
        System.out.println("🚪 Logout realizado");

        // Paso 7: Verificar logout
        wait.until(ExpectedConditions.urlContains("/login"));

        WebElement logoutMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.success"))
        );

        String mensajeLogout = logoutMessage.getText();
        Assert.assertTrue(mensajeLogout.contains("You logged out of the secure area!"),
                "El mensaje de logout no es el esperado");

        System.out.println("✅ Logout validado correctamente");
        System.out.println("🎉 Flujo de login exitoso completado");
    }

    /**
     * Verificación adicional de elementos en página de login
     */
    @Test(description = "Verificar elementos presentes en página de login")
    public void verificarElementosPaginaLogin() {
        System.out.println("🔍 Verificando elementos en página de login...");

        // Navegar a login
        navigateToPage("/login");

        // Verificar título de la página
        WebElement pageTitle = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.tagName("h2"))
        );
        Assert.assertEquals(pageTitle.getText(), "Login Page",
                "El título de la página no es correcto");

        // Verificar presencia de campos obligatorios
        Assert.assertTrue(driver.findElement(By.id("username")).isDisplayed(),
                "Campo username no está visible");

        Assert.assertTrue(driver.findElement(By.id("password")).isDisplayed(),
                "Campo password no está visible");

        Assert.assertTrue(driver.findElement(By.cssSelector("button[type='submit']")).isDisplayed(),
                "Botón de login no está visible");

        System.out.println("✅ Todos los elementos están presentes y visibles");
    }
}
