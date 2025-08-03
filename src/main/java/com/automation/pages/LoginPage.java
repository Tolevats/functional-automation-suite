package com.automation.pages;

import com.automation.utils.ScreenshotUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object Model - LoginPage
 */
@SuppressWarnings("unused")
public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Elementos de la página usando @FindBy
    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = ".flash.success")
    private WebElement successMessage;

    @FindBy(css = ".flash.error")
    private WebElement errorMessage;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navegar a la página de login
     */
    public void navigateToLogin() {
        driver.get("https://the-internet.herokuapp.com/login");
        waitForPageToLoad();
        System.out.println("🌐 Navegado a página de login");
    }

    /**
     * Esperar a que la página de login se cargue completamente
     */
    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("username")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("password")));
        System.out.println("✅ Página de login cargada completamente");
    }

    /**
     * Ingresar username
     * @param username - nombre de usuario
     */
    public void enterUsername(String username) {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameField));
            usernameField.clear();
            usernameField.sendKeys(username);
            System.out.println("👤 Username ingresado: " + username);
        } catch (Exception e) {
            System.err.println("❌ Error ingresando username: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "enter_username_error", e.getMessage());
            throw e;
        }
    }

    /**
     * Ingresar password
     * @param password - contraseña
     */
    public void enterPassword(String password) {
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordField));
            passwordField.clear();
            passwordField.sendKeys(password);
            System.out.println("🔐 Password ingresado: " + "*".repeat(password.length()));
        } catch (Exception e) {
            System.err.println("❌ Error ingresando password: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "enter_password_error", e.getMessage());
            throw e;
        }
    }

    /**
     * Hacer click en el botón de login
     */
    public void clickLoginButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            loginButton.click();
            System.out.println("🖱️ Click en botón de login");
        } catch (Exception e) {
            System.err.println("❌ Error haciendo click en login: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "click_login_error", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Realizar login completo
     * @param username - nombre de usuario
     * @param password - contraseña
     */
    public void performLogin(String username, String password) {
        System.out.println("🔄 Iniciando proceso de login...");
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        System.out.println("✅ Proceso de login completado");
    }

    /**
     * Verificar si el login fue exitoso
     * @return true si el login fue exitoso
     */
    public boolean isLoginSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successMessage));
            String message = successMessage.getText();
            System.out.println("✅ Login exitoso detectado: " + message);
            return message.contains("You logged into a secure area!");
        } catch (Exception e) {
            System.out.println("ℹ️ No se detectó mensaje de éxito");
            return false;
        }
    }

    /**
     * Verificar si el login falló
     * @return true si el login falló
     */
    public boolean isLoginFailed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            String message = errorMessage.getText();
            System.out.println("❌ Login fallido detectado: " + message);
            return message.contains("Your username is invalid!") ||
                    message.contains("Your password is invalid!");
        } catch (Exception e) {
            System.out.println("ℹ️ No se detectó mensaje de error");
            return false;
        }
    }

    /**
     * Obtener mensaje de error
     * @return texto del mensaje de error
     */
    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            String message = errorMessage.getText();
            System.out.println("📝 Mensaje de error obtenido: " + message);
            return message;
        } catch (Exception e) {
            System.out.println("ℹ️ No se pudo obtener mensaje de error");
            return "";
        }
    }

    /**
     * Obtener mensaje de éxito
     * @return texto del mensaje de éxito
     */
    public String getSuccessMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(successMessage));
            String message = successMessage.getText();
            System.out.println("📝 Mensaje de éxito obtenido: " + message);
            return message;
        } catch (Exception e) {
            System.out.println("ℹ️ No se pudo obtener mensaje de éxito");
            return "";
        }
    }

    /**
     * Verificar si estamos en área segura (página post-login)
     * @return true si estamos en área segura
     */
    public boolean isInSecureArea() {
        String currentUrl = driver.getCurrentUrl();
        boolean inSecureArea = currentUrl != null && currentUrl.contains("secure");
        System.out.println("🔒 Verificando área segura - URL: " + currentUrl + " - En área segura: " + inSecureArea);
        return inSecureArea;
    }

    /**
     * Realizar logout
     */
    public void performLogout() {
        try {
            if (isLogoutButtonVisible()) {
                wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
                logoutButton.click();
                System.out.println("🚪 Logout realizado");

                // Esperar a que regrese a la página de login
                wait.until(ExpectedConditions.urlContains("login"));
                System.out.println("✅ Regresado a página de login");
            } else {
                System.out.println("ℹ️ Botón de logout no visible, posiblemente ya deslogueado");
            }
        } catch (Exception e) {
            System.err.println("❌ Error durante logout: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "logout_error", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Verificar si el botón de logout está visible
     * @return true si el botón de logout está visible
     */
    public boolean isLogoutButtonVisible() {
        try {
            return logoutButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verificar si estamos en la página de login
     * @return true si estamos en la página de login
     */
    public boolean isOnLoginPage() {
        String currentUrl = driver.getCurrentUrl();
        boolean onLoginPage = currentUrl != null && currentUrl.contains("login");
        System.out.println("📍 Verificando página de login - URL: " + currentUrl + " - En login: " + onLoginPage);
        return onLoginPage;
    }

    /**
     * Obtener el título de la página
     * @return título de la página
     */
    public String getPageTitle() {
        String title = driver.getTitle();
        System.out.println("📄 Título de página: " + title);
        return title;
    }

    /**
     * Verificar si el campo username está visible
     * @return true si el campo está visible
     */
    public boolean isUsernameFieldVisible() {
        try {
            return usernameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verificar si el campo password está visible
     * @return true si el campo está visible
     */
    public boolean isPasswordFieldVisible() {
        try {
            return passwordField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Limpiar campos del formulario
     * Útil para casos de prueba que requieren limpiar el estado
     */
    public void clearFields() {
        try {
            if (isUsernameFieldVisible()) {
                usernameField.clear();
                System.out.println("🧹 Campo username limpiado");
            }
            if (isPasswordFieldVisible()) {
                passwordField.clear();
                System.out.println("🧹 Campo password limpiado");
            }
            System.out.println("🧹 Campos de formulario limpiados");
        } catch (Exception e) {
            System.err.println("❌ Error limpiando campos: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "clear_fields_error", e.getMessage());
        }
    }

    /**
     * Validar que todos los elementos esenciales estén presentes
     * @return true si todos los elementos están presentes
     */
    public boolean validatePageElements() {
        try {
            boolean allPresent = isUsernameFieldVisible() &&
                    isPasswordFieldVisible() &&
                    loginButton.isDisplayed();

            System.out.println("🔍 Validación de elementos de página: " + (allPresent ? "✅ EXITOSA" : "❌ FALLIDA"));
            return allPresent;
        } catch (Exception e) {
            System.err.println("❌ Error validando elementos de página: " + e.getMessage());
            return false;
        }
    }
}
