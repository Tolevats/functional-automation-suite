package com.automation.tests.element_interaction;

import com.automation.base.BaseTest;
import com.automation.utils.ValidationUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

/**
 * Interacción con elementos web
 */
public class ElementInteractionTest extends BaseTest {

    private WebDriverWait wait;

    /**
     * Test usando múltiples localizadores y tipos de espera
     * Métrica: Uso de al menos 3 localizadores y 2 tipos de espera
     */
    @Test(description = "Interacción con elementos usando múltiples localizadores")
    public void interaccionMultiplesLocalizadores() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        logInfo("🎯 Iniciando test de múltiples localizadores...");

        // Paso 1: Navegar a página con múltiples tipos de elementos
        logStep(1, "Navegando a página de hovers");
        navigateToPage("/hovers");

        // Localizador 1: By.tagName para encontrar elementos de imagen
        logStep(2, "Usando localizador By.tagName");
        List<WebElement> images = driver.findElements(By.tagName("img"));
        Assert.assertFalse(images.isEmpty(), "Deben existir imágenes en la página");
        logInfo("✅ Assert 1: Localizador By.tagName - " + images.size() + " imágenes encontradas");

        // Localizador 2: By.xpath para elementos específicos
        logStep(3, "Usando localizador By.xpath");
        WebElement firstFigure = ValidationUtils.validateElementVisible(
                driver,
                By.xpath("//div[@class='figure'][1]"),
                "Primera figura"
        );
        Assert.assertNotNull(firstFigure, "La primera figura no fue encontrada o no es visible.");
        logInfo("✅ Assert 2: Localizador By.xpath - Primera figura localizada");

        // Localizador 3: By.cssSelector para elementos con clase
        logStep(4, "Usando localizador By.cssSelector");
        List<WebElement> figures = driver.findElements(By.cssSelector("div.figure"));
        Assert.assertTrue(figures.size() >= 3, "Deben existir al menos 3 figuras");
        logInfo("✅ Assert 3: Localizador By.cssSelector - " + figures.size() + " figuras encontradas");

        // Tipo de espera 1: Explicit Wait con hover
        logStep(5, "Aplicando Explicit Wait con interacción hover");
        Actions actions = new Actions(driver);
        actions.moveToElement(firstFigure).perform();

        // Esperar a que aparezca el texto del hover
        WebElement hoverText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='figure'][1]//h5")
                )
        );
        Assert.assertNotNull(hoverText, "El texto del hover no apareció.");
        Assert.assertTrue(hoverText.isDisplayed(), "El texto del hover debe aparecer");
        logInfo("✅ Assert 4: Explicit Wait - Texto de hover aparece correctamente");

        // Tipo de espera 2: Implicit Wait con verificación de elemento
        logStep(6, "Verificando comportamiento con Implicit Wait");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        String hoverTextContent = hoverText.getText();
        Assert.assertNotNull(hoverTextContent, "El contenido del hover no debe ser null");
        Assert.assertFalse(hoverTextContent.isEmpty(), "El contenido del hover no debe estar vacío");
        logInfo("✅ Assert 5: Implicit Wait - Contenido: " + hoverTextContent);

        logInfo("🎉 Test de múltiples localizadores completado");
    }

    /**
     * Test de manejo de alertas JavaScript
     */
    @Test(description = "Validación de alertas y elementos dinámicos")
    public void validacionAlertas() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        logInfo("⚠️ Iniciando test de alertas...");

        // Paso 1: Navegar a página de alertas
        logStep(1, "Navegando a página de JavaScript Alerts");
        navigateToPage("/javascript_alerts");

        // Test Alert Simple
        logStep(2, "Probando Alert simple");
        WebElement alertButton = ValidationUtils.validateElementClickable(
                driver,
                By.xpath("//button[contains(text(),'Click for JS Alert')]"),
                "Botón de Alert"
        );
        Assert.assertNotNull(alertButton, "El botón de Alert simple no se encontró.");
        alertButton.click();

        // Esperar y manejar alert
        wait.until(ExpectedConditions.alertIsPresent());
        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "I am a JS Alert", "Texto de alert no coincide");
        driver.switchTo().alert().accept();
        logInfo("✅ Assert 6: Alert simple manejada correctamente");

        // Test Confirm
        logStep(3, "Probando Confirm dialog");
        WebElement confirmButton = driver.findElement(
                By.xpath("//button[contains(text(),'Click for JS Confirm')]")
        );
        confirmButton.click();

        wait.until(ExpectedConditions.alertIsPresent());
        String confirmText = driver.switchTo().alert().getText();
        Assert.assertEquals(confirmText, "I am a JS Confirm", "Texto de confirm no coincide");
        driver.switchTo().alert().dismiss(); // Cancelar
        logInfo("✅ Assert 7: Confirm dialog manejado correctamente");

        // Verificar resultado
        WebElement result = ValidationUtils.validateElementVisible(
                driver,
                By.id("result"),
                "Resultado"
        );
        Assert.assertNotNull(result, "El elemento de resultado no se encontró.");
        Assert.assertTrue(result.getText().contains("Cancel"), "Resultado debe mostrar 'Cancel'");
        logInfo("✅ Assert 8: Resultado de confirm verificado");

        // Test Prompt
        logStep(4, "Probando Prompt dialog");
        WebElement promptButton = driver.findElement(
                By.xpath("//button[contains(text(),'Click for JS Prompt')]")
        );
        promptButton.click();

        wait.until(ExpectedConditions.alertIsPresent());
        String promptText = driver.switchTo().alert().getText();
        Assert.assertEquals(promptText, "I am a JS prompt", "Texto de prompt no coincide");

        // Ingresar texto y aceptar
        driver.switchTo().alert().sendKeys("Texto de prueba automatizada");
        driver.switchTo().alert().accept();
        logInfo("✅ Assert 9: Prompt dialog con texto ingresado");

        // Verificar resultado del prompt
        ValidationUtils.validateElementText(
                driver,
                By.id("result"),
                "Texto de prueba automatizada",
                "Resultado del prompt"
        );
        logInfo("✅ Assert 10: Texto del prompt verificado en resultado");

        logInfo("🎉 Test de alertas completado");
    }

    /**
     * Test de elementos dinámicos y carga asíncrona
     */
    @Test(description = "Interacción con elementos dinámicos")
    public void elementosDinamicos() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        logInfo("🔄 Iniciando test de elementos dinámicos...");

        // Paso 1: Elementos que aparecen/desaparecen
        logStep(1, "Navegando a página de elementos dinámicos");
        navigateToPage("/dynamic_controls");

        // Test checkbox dinámico
        logStep(2, "Probando checkbox dinámico");
        ValidationUtils.validateElementVisible(
                driver,
                By.cssSelector("input[type='checkbox']"),
                "Checkbox dinámico"
        );

        WebElement removeButton = driver.findElement(By.xpath("//button[text()='Remove']"));
        removeButton.click();
        logInfo("🖱️ Click en botón Remove");

        // Esperar a que aparezca el mensaje de carga
        ValidationUtils.validateElementVisible(
                driver,
                By.id("loading"),
                "Mensaje de carga"
        );
        logInfo("✅ Assert 11: Mensaje de carga aparece");

        // Esperar a que el checkbox desaparezca
        ValidationUtils.waitForElementToDisappear(
                driver,
                By.cssSelector("input[type='checkbox']"),
                "Checkbox"
        );
        logInfo("✅ Assert 12: Checkbox desapareció correctamente");

        // Verificar mensaje "It's gone!"
        ValidationUtils.validateElementText(
                driver,
                By.id("message"),
                "It's gone!",
                "Mensaje de confirmación"
        );

        // Test input dinámico
        logStep(3, "Probando input dinámico");
        WebElement textInput = ValidationUtils.validateElementVisible(
                driver,
                By.cssSelector("input[type='text']"),
                "Campo de texto"
        );

        // Verificar que inicialmente está deshabilitado
        Assert.assertNotNull(textInput, "El campo de texto dinámico no se encontró.");
        Assert.assertFalse(textInput.isEnabled(), "El input debe estar inicialmente deshabilitado");
        logInfo("✅ Assert 13: Input inicialmente deshabilitado");

        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        // Esperar a que se habilite
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='text']")));
        Assert.assertTrue(textInput.isEnabled(), "El input debe estar habilitado después del click");
        logInfo("✅ Assert 14: Input habilitado correctamente");

        // Probar entrada de texto
        ValidationUtils.validateFieldAcceptsInput(
                textInput,
                "Texto de prueba dinámica",
                "Input dinámico"
        );

        logInfo("🎉 Test de elementos dinámicos completado");
    }

    /**
     * Test de dropdown y selects
     */
    @Test(description = "Interacción con dropdowns y selects")
    public void interaccionDropdowns() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        logInfo("📋 Iniciando test de dropdowns...");

        // Paso 1: Dropdown simple
        logStep(1, "Navegando a página de dropdown");
        navigateToPage("/dropdown");

        WebElement dropdown = ValidationUtils.validateElementVisible(
                driver,
                By.id("dropdown"),
                "Dropdown principal"
        );
        Assert.assertNotNull(dropdown, "El dropdown no se encontró.");
        Select select = new Select(dropdown);

        // Verificar opciones disponibles
        List<WebElement> options = select.getOptions();
        Assert.assertTrue(options.size() >= 3, "Debe haber al menos 3 opciones");
        logInfo("✅ Assert 15: Dropdown con " + options.size() + " opciones");

        // Seleccionar por índice
        select.selectByIndex(1);
        String selectedByIndex = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedByIndex, "Option 1", "Selección por índice debe ser 'Option 1'");
        logInfo("✅ Assert 16: Selección por índice: " + selectedByIndex);

        // Seleccionar por texto visible
        select.selectByVisibleText("Option 2");
        String selectedByText = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedByText, "Option 2", "Selección por texto debe ser 'Option 2'");
        logInfo("✅ Assert 17: Selección por texto: " + selectedByText);

        // Seleccionar por valor
        select.selectByValue("2");
        String selectedByValue = select.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedByValue, "Option 2", "Selección por valor debe ser 'Option 2'");
        logInfo("✅ Assert 18: Selección por valor confirmada");

        logInfo("🎉 Test de dropdowns completado");
    }

    /**
     * Test de frames e iframes
     */
    @Test(description = "Interacción con frames")
    public void interaccionFrames() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        logInfo("🖼️ Iniciando test de frames...");

        // Paso 1: Navegar a página con frames
        logStep(1, "Navegando a página de frames anidados");
        navigateToPage("/nested_frames");

        // Cambiar al frame superior
        driver.switchTo().frame("frame-top");
        logInfo("📍 Cambiado a frame superior");

        // Cambiar al frame izquierdo dentro del superior
        driver.switchTo().frame("frame-left");

        WebElement leftFrameContent = ValidationUtils.validateElementVisible(
                driver,
                By.tagName("body"),
                "Contenido del frame izquierdo"
        );
        Assert.assertNotNull(leftFrameContent, "El contenido del frame izquierdo no se encontró.");
        String leftText = leftFrameContent.getText();
        Assert.assertTrue(leftText.contains("LEFT"), "El frame izquierdo debe contener 'LEFT'");
        logInfo("✅ Assert 19: Frame izquierdo contiene: " + leftText);

        // Volver al frame padre y luego al principal
        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();
        logInfo("📍 Regresado al contenido principal");

        // Cambiar al frame inferior
        driver.switchTo().frame("frame-bottom");
        WebElement bottomFrameContent = ValidationUtils.validateElementVisible(
                driver,
                By.tagName("body"),
                "Contenido del frame inferior"
        );
        Assert.assertNotNull(bottomFrameContent, "El contenido del frame inferior no se encontró.");
        String bottomText = bottomFrameContent.getText();
        Assert.assertTrue(bottomText.contains("BOTTOM"), "El frame inferior debe contener 'BOTTOM'");
        logInfo("✅ Assert 20: Frame inferior contiene: " + bottomText);

        // Volver al contenido principal
        driver.switchTo().defaultContent();
        logInfo("🎉 Test de frames completado");
    }
}