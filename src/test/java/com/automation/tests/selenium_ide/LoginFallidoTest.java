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
 * Prueba de Login Fallido - Exportada desde Selenium IDE y optimizada
 * Lección 2: Prototipado con Selenium IDE
 */
public class LoginFallidoTest extends BaseTest {

    private WebDriverWait wait;

    /**
     * Flujo de login con credenciales inválidas
     * Basado en grabación con Selenium IDE
     */
    @Test(description = "Login fallido con credenciales inválidas")
    public void loginFallidoCredencialesInvalidas() {
        // Inicializar WebDriverWait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("🎬 Iniciando flujo de login fallido...");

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

        // Paso 3: Ingresar credenciales inválidas
        usernameField.clear();
        usernameField.sendKeys("usuario_inexistente");
        System.out.println("👤 Username inválido ingresado: usuario_inexistente");

        passwordField.clear();
        passwordField.sendKeys("password_incorrecto");
        System.out.println("🔐 Password inválido ingresado");

        // Paso 4: Hacer clic en Login
        loginButton.click();
        System.out.println("🖱️ Clic en botón Login");

        // Paso 5: Verificar mensaje de error
        WebElement errorMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.error"))
        );

        String mensajeError = errorMessage.getText();
        System.out.println("📋 Mensaje de error recibido: " + mensajeError);

        // Validaciones
        Assert.assertTrue(mensajeError.contains("Your username is invalid!"),
                "El mensaje de error no es el esperado. Mensaje actual: " + mensajeError);

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "No se mantuvo en la página de login después del error");

        System.out.println("✅ Error de login validado correctamente");
        System.out.println("🎉 Flujo de login fallido completado");
    }

    /**
     * Flujo de login con username válido pero password inválido
     */
    @Test(description = "Login fallido con username válido y password inválido")
    public void loginFallidoPasswordIncorrecto() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("🎬 Iniciando flujo de login con password incorrecto...");

        // Navegar a login
        navigateToPage("/login");

        // Localizar elementos
        WebElement usernameField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("username"))
        );
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));

        // Ingresar username válido con password inválido
        usernameField.clear();
        usernameField.sendKeys("tomsmith");
        System.out.println("👤 Username válido ingresado: tomsmith");

        passwordField.clear();
        passwordField.sendKeys("password_incorrecto");
        System.out.println("🔐 Password inválido ingresado");

        // Intentar login
        loginButton.click();

        // Verificar error
        WebElement errorMessage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".flash.error"))
        );

        String mensajeError = errorMessage.getText();
        System.out.println("📋 Mensaje de error: " + mensajeError);

        Assert.assertTrue(mensajeError.contains("Your password is invalid!"),
                "El mensaje de error no corresponde a password inválido");

        System.out.println("✅ Error de password validado correctamente");
    }

    /**
     * Flujo de login con campos vacíos
     */
    @Test(description = "Login fallido con campos vacíos")
    public void loginFallidoCamposVacios() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("🎬 Probando login con campos vacíos...");

        // Navegar a login
        navigateToPage("/login");

        // Localizar botón y hacer clic sin llenar campos
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
        );

        loginButton.click();
        System.out.println("🖱️ Intento de login con campos vacíos");

        // Verificar que sigue en la página de login
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                "Debería mantenerse en la página de login");

        System.out.println("✅ Validación de campos vacíos completada");
    }
}
