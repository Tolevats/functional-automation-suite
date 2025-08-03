package com.automation.tests.pom_tests;

import com.automation.base.BaseTest;
import com.automation.pages.LoginPage;
import com.automation.pages.RegisterPage;
import com.automation.utils.ScreenshotUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Pruebas usando Page Object Model
 * Objetivo: Organizar el código bajo el patrón POM y capturar resultados de ejecución
 * Métricas: 2 clases POM, 4 capturas en fallos
 */

public class POMTest extends BaseTest {

    private LoginPage loginPage;
    private RegisterPage registerPage;

    /**
     * Test de login exitoso usando POM
     */
    @Test(description = "Login exitoso usando Page Object Model")
    public void loginExitosoConPOM() {
        logInfo("🎬 Iniciando test de login exitoso con POM...");

        // Inicializar página de login
        loginPage = new LoginPage(driver);

        logStep(1, "Navegando a página de login");
        loginPage.navigateToLogin();

        // Verificar que estamos en la página correcta
        Assert.assertTrue(loginPage.isOnLoginPage(), "Debe estar en página de login");
        Assert.assertTrue(loginPage.isUsernameFieldVisible(), "Campo username debe estar visible");
        Assert.assertTrue(loginPage.isPasswordFieldVisible(), "Campo password debe estar visible");
        logInfo("✅ Assert 1-3: Página de login cargada correctamente con campos visibles");

        logStep(2, "Realizando login con credenciales válidas");
        loginPage.performLogin("tomsmith", "SuperSecretPassword!");

        logStep(3, "Verificando login exitoso");
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login debe ser exitoso");
        Assert.assertTrue(loginPage.isInSecureArea(), "Debe estar en área segura");

        String successMessage = loginPage.getSuccessMessage();
        Assert.assertTrue(successMessage.contains("You logged into a secure area!"),
                "Mensaje de éxito debe estar presente");
        logInfo("✅ Assert 4-6: Login exitoso verificado correctamente");

        logStep(4, "Realizando logout");
        loginPage.performLogout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "Debe regresar a página de login");
        logInfo("✅ Assert 7: Logout completado correctamente");

        // Capturar screenshot de éxito
        ScreenshotUtils.captureScreenshot(driver, "login_exitoso_pom");

        logInfo("🎉 Test de login exitoso con POM completado");
    }

    /**
     * Test de login fallido usando POM
     */
    @Test(description = "Login fallido usando Page Object Model")
    public void loginFallidoConPOM() {
        logInfo("🎬 Iniciando test de login fallido con POM...");

        loginPage = new LoginPage(driver);

        logStep(1, "Navegando a página de login");
        loginPage.navigateToLogin();

        logStep(2, "Intentando login con credenciales inválidas");
        loginPage.performLogin("usuario_invalido", "password_incorrecto");

        logStep(3, "Verificando login fallido");
        Assert.assertTrue(loginPage.isLoginFailed(), "Login debe fallar");
        Assert.assertFalse(loginPage.isInSecureArea(), "No debe estar en área segura");

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(), "Debe haber mensaje de error");
        Assert.assertTrue(errorMessage.contains("Your username is invalid!") ||
                        errorMessage.contains("Your password is invalid!"),
                "Mensaje de error debe ser apropiado");
        logInfo("✅ Assert 8-11: Login fallido verificado correctamente");

        // Capturar screenshot de error automáticamente
        ScreenshotUtils.captureErrorScreenshot(driver, "login_fallido_pom", "Credenciales inválidas");

        logInfo("🎉 Test de login fallido con POM completado");
    }

    /**
     * Test de registro exitoso usando POM
     */
    @Test(description = "Registro exitoso usando Page Object Model")
    public void registroExitosoConPOM() {
        logInfo("🎬 Iniciando test de registro exitoso con POM...");

        registerPage = new RegisterPage(driver);

        logStep(1, "Realizando proceso completo de registro");
        boolean registroExitoso = registerPage.performCompleteRegistration(
                "usuario@test.com",           // email válido
                "Password123!",               // contraseña fuerte
                "Password123!",               // confirmación coincide
                "25",                        // edad válida
                "Option 1",                  // país válido
                true                         // acepta términos
        );

        Assert.assertTrue(registroExitoso, "El registro debe ser exitoso");
        logInfo("✅ Assert 12: Registro exitoso completado");

        logStep(2, "Verificando validaciones individuales");
        Assert.assertTrue(registerPage.validateEmailFormat("usuario@test.com"),
                "Email debe tener formato válido");
        Assert.assertTrue(registerPage.validatePasswordStrength("Password123!"),
                "Contraseña debe ser fuerte");
        logInfo("✅ Assert 13-14: Validaciones individuales exitosas");

        // Capturar screenshot de éxito
        ScreenshotUtils.captureScreenshot(driver, "registro_exitoso_pom");

        logInfo("🎉 Test de registro exitoso con POM completado");
    }

    /**
     * Test de registro fallido usando POM
     */
    @Test(description = "Registro fallido usando Page Object Model")
    public void registroFallidoConPOM() {
        logInfo("🎬 Iniciando test de registro fallido con POM...");

        registerPage = new RegisterPage(driver);

        logStep(1, "Intentando registro con email inválido");
        boolean registroFallido1 = registerPage.performCompleteRegistration(
                "email_invalido",             // email sin formato válido
                "Password123!",
                "Password123!",
                "25",
                "Option 1",
                true
        );

        Assert.assertFalse(registroFallido1, "Registro debe fallar con email inválido");
        logInfo("✅ Assert 15: Registro fallido por email inválido");

        // Capturar screenshot de error
        ScreenshotUtils.captureErrorScreenshot(driver, "registro_email_invalido", "Email format invalid");

        logStep(2, "Intentando registro con contraseña débil");
        boolean registroFallido2 = registerPage.performCompleteRegistration(
                "usuario@test.com",
                "123",                       // contraseña débil
                "123",
                "25",
                "Option 1",
                true
        );

        Assert.assertFalse(registroFallido2, "Registro debe fallar con contraseña débil");
        logInfo("✅ Assert 16: Registro fallido por contraseña débil");

        // Capturar screenshot de error
        ScreenshotUtils.captureErrorScreenshot(driver, "registro_password_debil", "Weak password");

        logStep(3, "Intentando registro con contraseñas que no coinciden");
        boolean registroFallido3 = registerPage.performCompleteRegistration(
                "usuario@test.com",
                "Password123!",
                "Password456!",              // confirmación diferente
                "25",
                "Option 1",
                true
        );

        Assert.assertFalse(registroFallido3, "Registro debe fallar con contraseñas diferentes");
        logInfo("✅ Assert 17: Registro fallido por contraseñas diferentes");

        // Capturar screenshot de error
        ScreenshotUtils.captureErrorScreenshot(driver, "registro_password_mismatch", "Password mismatch");

        logStep(4, "Intentando registro sin aceptar términos");
        boolean registroFallido4 = registerPage.performCompleteRegistration(
                "usuario@test.com",
                "Password123!",
                "Password123!",
                "25",
                "Option 1",
                false                        // no acepta términos
        );

        Assert.assertFalse(registroFallido4, "Registro debe fallar sin aceptar términos");
        logInfo("✅ Assert 18: Registro fallido por no aceptar términos");

        // Capturar screenshot de error
        ScreenshotUtils.captureErrorScreenshot(driver, "registro_sin_terminos", "Terms not accepted");

        logInfo("🎉 Test de registro fallido con POM completado - 4 errores capturados");
    }

    /**
     * Test de validaciones de campos individuales
     */
    @Test(description = "Validaciones de campos individuales usando POM")
    public void validacionesCamposIndividuales() {
        logInfo("🎬 Iniciando test de validaciones individuales...");

        registerPage = new RegisterPage(driver);

        logStep(1, "Validando formatos de email");
        Assert.assertTrue(registerPage.validateEmailFormat("test@domain.com"),
                "Email válido debe pasar validación");
        Assert.assertFalse(registerPage.validateEmailFormat("email_sin_arroba"),
                "Email sin @ debe fallar");
        Assert.assertFalse(registerPage.validateEmailFormat("@domain.com"),
                "Email que inicia con @ debe fallar");
        Assert.assertFalse(registerPage.validateEmailFormat("test@"),
                "Email que termina con @ debe fallar");
        logInfo("✅ Assert 19-22: Validaciones de email funcionan correctamente");

        logStep(2, "Validando fortaleza de contraseñas");
        Assert.assertTrue(registerPage.validatePasswordStrength("MyStr0ng!Pass"),
                "Contraseña fuerte debe pasar validación");
        Assert.assertFalse(registerPage.validatePasswordStrength("123"),
                "Contraseña corta debe fallar");
        Assert.assertFalse(registerPage.validatePasswordStrength("password"),
                "Contraseña sin mayúsculas ni números debe fallar");
        Assert.assertFalse(registerPage.validatePasswordStrength("PASSWORD123"),
                "Contraseña sin minúsculas debe fallar");
        logInfo("✅ Assert 23-26: Validaciones de contraseña funcionan correctamente");

        logStep(3, "Probando entrada de edad");
        registerPage.enterAge("25");
        registerPage.enterAge("abc"); // Esto debería generar advertencia
        logInfo("✅ Entrada de edad probada con valores válidos e inválidos");

        logStep(4, "Probando selección de país");
        registerPage.selectCountry("Option 1");
        registerPage.selectCountry("Option 2");
        logInfo("✅ Selección de país probada");

        logStep(5, "Probando términos y condiciones");
        registerPage.acceptTermsAndConditions(true);  // Aceptar todos
        registerPage.acceptTermsAndConditions(false); // Rechazar todos
        logInfo("✅ Términos y condiciones probados");

        logInfo("🎉 Test de validaciones individuales completado");
    }
}
