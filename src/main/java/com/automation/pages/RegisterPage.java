package com.automation.pages;

import com.automation.utils.ScreenshotUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Model - RegisterPage
 * Clase que representa una página de registro simulada
 * Usa la página de formularios de The Internet para simular registro
 */
@SuppressWarnings("unused")
public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Elementos para simular formulario de registro
    @FindBy(id = "dropdown")
    private WebElement countryDropdown;

    @FindBy(css = "input[type='checkbox']")
    private List<WebElement> checkboxes;

    @FindBy(css = "input[type='radio']")
    private List<WebElement> radioButtons;

    @FindBy(css = "input[type='text'], input[type='number']")
    private List<WebElement> inputFields;

    @FindBy(css = "button, input[type='submit']")
    private List<WebElement> submitButtons;

    @FindBy(css = ".flash")
    private WebElement flashMessage;

    // Constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navegar a página de dropdown (simula selección de país)
     */
    public void navigateToCountrySelection() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
        waitForPageToLoad();
        System.out.println("🌐 Navegado a selección de país");
    }

    /**
     * Navegar a página de checkboxes (simula términos y condiciones)
     */
    public void navigateToTermsAndConditions() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        waitForPageToLoad();
        System.out.println("🌐 Navegado a términos y condiciones");
    }

    /**
     * Navegar a página de entrada de datos
     */
    public void navigateToDataEntry() {
        driver.get("https://the-internet.herokuapp.com/inputs");
        waitForPageToLoad();
        System.out.println("🌐 Navegado a entrada de datos");
    }

    /**
     * Esperar a que la página se cargue
     */
    private void waitForPageToLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        System.out.println("✅ Página cargada completamente");
    }

    /**
     * Seleccionar país del dropdown
     * @param country - país a seleccionar ("Option 1" o "Option 2")
     */
    public void selectCountry(String country) {
        try {
            navigateToCountrySelection();
            wait.until(ExpectedConditions.visibilityOf(countryDropdown));

            Select select = new Select(countryDropdown);
            select.selectByVisibleText(country);

            String selectedCountry = select.getFirstSelectedOption().getText();
            System.out.println("🌍 País seleccionado: " + selectedCountry);

            // Capturar screenshot del éxito
            ScreenshotUtils.captureScreenshot(driver, "select_country_success");

        } catch (Exception e) {
            System.err.println("❌ Error seleccionando país: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "select_country_error", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Aceptar términos y condiciones
     * @param acceptAll - true para aceptar todos los términos
     */
    public void acceptTermsAndConditions(boolean acceptAll) {
        try {
            navigateToTermsAndConditions();

            // Buscar todos los checkboxes disponibles
            List<WebElement> allCheckboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
            System.out.println("📋 Encontrados " + allCheckboxes.size() + " términos y condiciones");

            for (int i = 0; i < allCheckboxes.size(); i++) {
                WebElement checkbox = allCheckboxes.get(i);
                boolean isChecked = checkbox.isSelected();

                if (acceptAll && !isChecked) {
                    checkbox.click();
                    System.out.println("✅ Término " + (i + 1) + " aceptado");
                } else if (!acceptAll && isChecked) {
                    checkbox.click();
                    System.out.println("❌ Término " + (i + 1) + " rechazado");
                }
            }

            // Capturar screenshot del estado final
            ScreenshotUtils.captureScreenshot(driver, "terms_conditions_" + (acceptAll ? "accepted" : "rejected"));

        } catch (Exception e) {
            System.err.println("❌ Error manejando términos y condiciones: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "terms_conditions_error", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Ingresar edad en campo numérico
     * @param age - edad a ingresar
     */
    public void enterAge(String age) {
        try {
            navigateToDataEntry();

            WebElement numberInput = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='number']"))
            );

            numberInput.clear();
            numberInput.sendKeys(age);

            String enteredValue = numberInput.getAttribute("value");
            System.out.println("🎂 Edad ingresada: " + enteredValue);

            // Validar que la edad es válida (solo números)
            if (!age.matches("\\d+")) {
                System.out.println("⚠️ Advertencia: Edad contiene caracteres no numéricos");
                ScreenshotUtils.captureScreenshot(driver, "invalid_age_warning");
            }

        } catch (Exception e) {
            System.err.println("❌ Error ingresando edad: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "enter_age_error", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Validar formato de email (simulado con validación de entrada)
     * @param email - email a validar
     * @return true si el formato es válido
     */
    public boolean validateEmailFormat(String email) {
        try {
            System.out.println("📧 Validando formato de email: " + email);

            // Validación básica de formato de email
            boolean isValid = email.contains("@") &&
                    email.contains(".") &&
                    email.length() > 5 &&
                    !email.startsWith("@") &&
                    !email.endsWith("@");

            if (isValid) {
                System.out.println("✅ Formato de email válido");
                ScreenshotUtils.captureScreenshot(driver, "valid_email_format");
            } else {
                System.out.println("❌ Formato de email inválido");
                ScreenshotUtils.captureErrorScreenshot(driver, "invalid_email_format", "Email format invalid: " + email);
            }

            return isValid;

        } catch (Exception e) {
            System.err.println("❌ Error validando email: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "email_validation_error", e.getMessage());
            return false;
        }
    }

    /**
     * Validar fortaleza de contraseña
     * @param password - contraseña a validar
     * @return true si la contraseña es fuerte
     */
    public boolean validatePasswordStrength(String password) {
        try {
            System.out.println("🔐 Validando fortaleza de contraseña...");

            boolean hasMinLength = password.length() >= 8;
            boolean hasUpperCase = password.matches(".*[A-Z].*");
            boolean hasLowerCase = password.matches(".*[a-z].*");
            boolean hasDigit = password.matches(".*\\d.*");
            boolean hasSpecialChar = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

            boolean isStrong = hasMinLength && hasUpperCase && hasLowerCase && hasDigit && hasSpecialChar;

            System.out.println("📊 Análisis de contraseña:");
            System.out.println("  - Longitud mínima (8+): " + hasMinLength);
            System.out.println("  - Mayúsculas: " + hasUpperCase);
            System.out.println("  - Minúsculas: " + hasLowerCase);
            System.out.println("  - Números: " + hasDigit);
            System.out.println("  - Caracteres especiales: " + hasSpecialChar);
            System.out.println("  - Contraseña fuerte: " + isStrong);

            if (isStrong) {
                ScreenshotUtils.captureScreenshot(driver, "strong_password_validation");
            } else {
                ScreenshotUtils.captureErrorScreenshot(driver, "weak_password_validation", "Password is weak");
            }

            return isStrong;

        } catch (Exception e) {
            System.err.println("❌ Error validando contraseña: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "password_validation_error", e.getMessage());
            return false;
        }
    }

    /**
     * Simular proceso completo de registro
     * @param email - email del usuario
     * @param password - contraseña
     * @param confirmPassword - confirmación de contraseña
     * @param age - edad
     * @param country - país
     * @param acceptTerms - aceptar términos
     * @return true si el registro es exitoso
     */
    public boolean performCompleteRegistration(String email, String password, String confirmPassword,
                                               String age, String country, boolean acceptTerms) {
        try {
            System.out.println("🎬 Iniciando proceso completo de registro...");
            System.out.println("📧 Email: " + email);
            System.out.println("🎂 Edad: " + age);
            System.out.println("🌍 País: " + country);
            System.out.println("📋 Acepta términos: " + acceptTerms);

            // Paso 1: Validar email
            if (!validateEmailFormat(email)) {
                System.out.println("❌ Registro fallido: Email inválido");
                return false;
            }

            // Paso 2: Validar contraseña
            if (!validatePasswordStrength(password)) {
                System.out.println("❌ Registro fallido: Contraseña débil");
                return false;
            }

            // Paso 3: Validar confirmación de contraseña
            if (!password.equals(confirmPassword)) {
                System.out.println("❌ Registro fallido: Contraseñas no coinciden");
                ScreenshotUtils.captureErrorScreenshot(driver, "password_mismatch", "Passwords do not match");
                return false;
            }

            // Paso 4: Ingresar edad
            enterAge(age);

            // Paso 5: Seleccionar país
            selectCountry(country);

            // Paso 6: Aceptar términos
            if (!acceptTerms) {
                System.out.println("❌ Registro fallido: Términos no aceptados");
                return false;
            }
            acceptTermsAndConditions(true);

            System.out.println("✅ Proceso de registro completado exitosamente");
            ScreenshotUtils.captureScreenshot(driver, "registration_success");
            return true;

        } catch (Exception e) {
            System.err.println("❌ Error en proceso de registro: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "registration_complete_error", e.getMessage());
            return false;
        }
    }

    /**
     * Verificar si estamos en una página de registro válida
     * @return true si estamos en página de registro
     */
    public boolean isOnRegistrationPage() {
        String currentUrl = driver.getCurrentUrl();
        boolean onRegPage = (currentUrl != null && currentUrl.contains("dropdown")) ||
                (currentUrl != null && currentUrl.contains("checkboxes")) ||
                (currentUrl != null && currentUrl.contains("inputs"));
        System.out.println("📍 Verificando página de registro - URL: " + currentUrl + " - En registro: " + onRegPage);
        return onRegPage;
    }

    /**
     * Obtener mensaje de validación (si existe)
     * @return mensaje de validación
     */
    public String getValidationMessage() {
        try {
            if (flashMessage.isDisplayed()) {
                String message = flashMessage.getText();
                System.out.println("📝 Mensaje de validación: " + message);
                return message;
            }
        } catch (Exception e) {
            System.out.println("ℹ️ No hay mensaje de validación visible");
        }
        return "";
    }

    /**
     * Simular envío de formulario de registro
     */
    public void submitRegistrationForm() {
        try {
            System.out.println("📤 Enviando formulario de registro...");

            // Buscar cualquier botón de envío disponible
            List<WebElement> buttons = driver.findElements(By.cssSelector("button, input[type='submit']"));

            if (!buttons.isEmpty()) {
                WebElement submitButton = buttons.getFirst();
                wait.until(ExpectedConditions.elementToBeClickable(submitButton));
                submitButton.click();
                System.out.println("✅ Formulario enviado");
                ScreenshotUtils.captureScreenshot(driver, "form_submitted");
            } else {
                System.out.println("ℹ️ No se encontró botón de envío, simulando envío completado");
                ScreenshotUtils.captureScreenshot(driver, "no_submit_button");
            }

        } catch (Exception e) {
            System.err.println("❌ Error enviando formulario: " + e.getMessage());
            ScreenshotUtils.captureErrorScreenshot(driver, "submit_form_error", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    /**
     * Limpiar todos los campos del formulario
     */
    public void clearAllFields() {
        try {
            System.out.println("🧹 Limpiando todos los campos del formulario...");

            // Limpiar campos de texto y numéricos
            List<WebElement> inputs = driver.findElements(By.cssSelector("input[type='text'], input[type='number']"));
            for (WebElement input : inputs) {
                if (input.isDisplayed() && input.isEnabled()) {
                    input.clear();
                }
            }

            System.out.println("✅ Campos limpiados");

        } catch (Exception e) {
            System.err.println("❌ Error limpiando campos: " + e.getMessage());
        }
    }
}
