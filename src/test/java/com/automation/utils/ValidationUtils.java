package com.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

/**
 * Utilidades para validaciones comunes en pruebas de automatización
 * Lección 3: Automatización de flujos críticos
 */
@SuppressWarnings("unused") // Suppress unused warnings for utility class methods
public class ValidationUtils {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    /**
     * Valida que un elemento esté presente y visible
     * @param driver - WebDriver instance
     * @param locator - localizador del elemento
     * @param elementName - nombre descriptivo del elemento
     * @return WebElement encontrado
     */
    public static WebElement validateElementVisible(WebDriver driver, By locator, String elementName) {
        if (driver == null || locator == null) {
            Assert.fail("❌ Driver o locator es null para elemento: " + elementName);
        }

        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);

        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            System.out.println("✅ Elemento visible confirmado: " + elementName);
            return element;
        } catch (Exception e) {
            Assert.fail("❌ Elemento no visible: " + elementName + " - " + e.getMessage());
            return null;
        }
    }

    /**
     * Valida que un elemento esté presente y clickeable
     * @param driver - WebDriver instance
     * @param locator - localizador del elemento
     * @param elementName - nombre descriptivo del elemento
     * @return WebElement encontrado
     */
    public static WebElement validateElementClickable(WebDriver driver, By locator, String elementName) {
        if (driver == null || locator == null) {
            Assert.fail("❌ Driver o locator es null para elemento: " + elementName);
        }

        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);

        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            System.out.println("✅ Elemento clickeable confirmado: " + elementName);
            return element;
        } catch (Exception e) {
            Assert.fail("❌ Elemento no clickeable: " + elementName + " - " + e.getMessage());
            return null;
        }
    }

    /**
     * Valida que un texto específico esté presente en un elemento
     * @param driver - WebDriver instance
     * @param locator - localizador del elemento
     * @param expectedText - texto esperado
     * @param elementName - nombre descriptivo del elemento
     */
    public static void validateElementText(WebDriver driver, By locator, String expectedText, String elementName) {
        if (driver == null || locator == null || expectedText == null) {
            Assert.fail("❌ Parámetros null en validateElementText para: " + elementName);
        }

        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);

        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            String actualText = element.getText();

            Assert.assertTrue(actualText.contains(expectedText),
                    "Texto esperado no encontrado en " + elementName +
                            ". Esperado: '" + expectedText + "', Actual: '" + actualText + "'");

            System.out.println("✅ Texto validado en " + elementName + ": '" + expectedText + "'");
        } catch (Exception e) {
            Assert.fail("❌ Error validando texto en " + elementName + " - " + e.getMessage());
        }
    }

    /**
     * Valida que una URL contenga un texto específico
     * @param driver - WebDriver instance
     * @param expectedUrlPart - parte de URL esperada
     * @param description - descripción de la validación
     */
    public static void validateUrlContains(WebDriver driver, String expectedUrlPart, String description) {
        if (driver == null || expectedUrlPart == null) {
            Assert.fail("❌ Driver o expectedUrlPart es null en validateUrlContains");
        }

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl == null) {
            Assert.fail("❌ URL actual es null - " + description);
        }

        Assert.assertTrue(currentUrl.contains(expectedUrlPart),
                "URL no contiene la parte esperada. " + description +
                        ". Esperado: '" + expectedUrlPart + "', URL actual: '" + currentUrl + "'");

        System.out.println("✅ URL validada - " + description + ": " + currentUrl);
    }

    /**
     * Valida que un título de página sea el esperado
     * @param driver - WebDriver instance
     * @param expectedTitle - título esperado
     */
    public static void validatePageTitle(WebDriver driver, String expectedTitle) {
        if (driver == null || expectedTitle == null) {
            Assert.fail("❌ Driver o expectedTitle es null en validatePageTitle");
        }

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, expectedTitle,
                "Título de página no coincide. Esperado: '" + expectedTitle +
                        "', Actual: '" + actualTitle + "'");

        System.out.println("✅ Título de página validado: '" + actualTitle + "'");
    }

    /**
     * Valida que una lista de elementos tenga al menos un número mínimo de items
     * @param driver - WebDriver instance
     * @param locator - localizador de los elementos
     * @param minCount - número mínimo esperado
     * @param elementName - nombre descriptivo de los elementos
     * @return lista de elementos encontrados
     */
    public static List<WebElement> validateElementCount(WebDriver driver, By locator, int minCount, String elementName) {
        if (driver == null || locator == null) {
            Assert.fail("❌ Driver o locator es null en validateElementCount");
        }

        List<WebElement> elements = driver.findElements(locator);

        Assert.assertTrue(elements.size() >= minCount,
                "Número insuficiente de " + elementName +
                        ". Esperado mínimo: " + minCount + ", Encontrado: " + elements.size());

        System.out.println("✅ Cantidad de " + elementName + " validada: " + elements.size() + " (mínimo: " + minCount + ")");
        return elements;
    }

    /**
     * Valida que un campo de formulario acepte entrada de texto
     * @param element - elemento del formulario
     * @param testText - texto de prueba
     * @param fieldName - nombre del campo
     */
    public static void validateFieldAcceptsInput(WebElement element, String testText, String fieldName) {
        if (element == null || testText == null) {
            Assert.fail("❌ Element o testText es null en validateFieldAcceptsInput");
        }

        try {
            element.clear();
            element.sendKeys(testText);

            String inputValue = element.getAttribute("value");
            Assert.assertEquals(inputValue, testText,
                    "El campo " + fieldName + " no acepta la entrada correctamente");

            System.out.println("✅ Campo " + fieldName + " acepta entrada: '" + testText + "'");
        } catch (Exception e) {
            Assert.fail("❌ Error validando entrada en campo " + fieldName + " - " + e.getMessage());
        }
    }

    /**
     * Valida que un elemento tenga un atributo específico con valor esperado
     * @param element - elemento a validar
     * @param attributeName - nombre del atributo
     * @param expectedValue - valor esperado
     * @param elementName - nombre descriptivo del elemento
     */
    public static void validateElementAttribute(WebElement element, String attributeName,
                                                String expectedValue, String elementName) {
        if (element == null || attributeName == null || expectedValue == null) {
            Assert.fail("❌ Parámetros null en validateElementAttribute");
        }

        String actualValue = element.getAttribute(attributeName);

        Assert.assertEquals(actualValue, expectedValue,
                "Atributo '" + attributeName + "' del elemento " + elementName +
                        " no tiene el valor esperado. Esperado: '" + expectedValue +
                        "', Actual: '" + actualValue + "'");

        System.out.println("✅ Atributo validado - " + elementName +
                "[" + attributeName + "]: '" + actualValue + "'");
    }

    /**
     * Espera hasta que un elemento desaparezca de la página
     * @param driver - WebDriver instance
     * @param locator - localizador del elemento
     * @param elementName - nombre descriptivo del elemento
     */
    public static void waitForElementToDisappear(WebDriver driver, By locator, String elementName) {
        if (driver == null || locator == null) {
            Assert.fail("❌ Driver o locator es null en waitForElementToDisappear");
        }

        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            System.out.println("✅ Elemento desapareció como esperado: " + elementName);
        } catch (Exception e) {
            Assert.fail("❌ Elemento no desapareció: " + elementName + " - " + e.getMessage());
        }
    }

    /**
     * Valida mensaje de error con múltiples posibles textos
     * @param driver - WebDriver instance
     * @param locator - localizador del mensaje
     * @param possibleMessages - array de posibles mensajes de error
     * @param context - contexto de la validación
     */
    public static void validateErrorMessage(WebDriver driver, By locator,
                                            String[] possibleMessages, String context) {
        if (driver == null || locator == null || possibleMessages == null) {
            Assert.fail("❌ Parámetros null en validateErrorMessage");
        }

        WebDriverWait wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);

        try {
            WebElement errorElement = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            String actualMessage = errorElement.getText();

            boolean messageFound = false;
            for (String expectedMessage : possibleMessages) {
                if (actualMessage.contains(expectedMessage)) {
                    messageFound = true;
                    System.out.println("✅ Mensaje de error validado en " + context + ": '" + expectedMessage + "'");
                    break;
                }
            }

            Assert.assertTrue(messageFound,
                    "Ninguno de los mensajes de error esperados fue encontrado en " + context +
                            ". Mensaje actual: '" + actualMessage + "'");

        } catch (Exception e) {
            Assert.fail("❌ Error validando mensaje de error en " + context + " - " + e.getMessage());
        }
    }
}
