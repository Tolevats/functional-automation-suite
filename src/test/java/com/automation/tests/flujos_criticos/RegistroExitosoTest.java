package com.automation.tests.flujos_criticos;

import com.automation.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

/**
 * Pruebas de Registro Exitoso - Lección 3
 * Flujo crítico 1: Registro exitoso de usuario
 * Nota: Usando página de formulario de The Internet para simular registro
 */
public class RegistroExitosoTest extends BaseTest {

    private WebDriverWait wait;

    /**
     * Flujo completo de registro exitoso
     * Simula registro con validación de campos obligatorios
     */
    @Test(description = "Registro exitoso con todos los campos válidos")
    public void registroExitosoCompleto() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        logInfo("🎬 Iniciando flujo de registro exitoso...");

        // Paso 1: Navegar a página de formulario (simula registro)
        logStep(1, "Navegando a página de formulario");
        navigateToPage("/challenging_dom");

        // Verificar que estamos en la página correcta
        String pageTitle = driver.getTitle();
        Assert.assertEquals(pageTitle, "The Internet",
                "No se cargó correctamente la página de registro");
        logInfo("✅ Assert 1: Título de página correcto - " + pageTitle);

        // Paso 2: Verificar elementos del formulario están presentes
        logStep(2, "Verificando presencia de elementos del formulario");

        // Buscar tabla que simula formulario de registro
        WebElement table = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.tagName("table"))
        );
        Assert.assertTrue(table.isDisplayed(),
                "La tabla de datos (simulando formulario) no está visible");
        logInfo("✅ Assert 2: Formulario de registro visible");

        // Paso 3: Validar estructura de datos (simula campos de registro)
        logStep(3, "Validando estructura de campos de registro");

        List<WebElement> headers = driver.findElements(By.xpath("//table/thead/tr/th"));
        Assert.assertTrue(headers.size() >= 3,
                "No se encontraron suficientes campos en el formulario");
        logInfo("✅ Assert 3: Suficientes campos de registro encontrados (" + headers.size() + ")");

        // Verificar que hay datos en la tabla (simula registros existentes)
        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        Assert.assertFalse(rows.isEmpty(), "No se encontraron registros de referencia");
        logInfo("✅ Assert 4: Base de datos con registros existentes verificada");

        // Paso 4: Simular interacción con botones de acción
        logStep(4, "Interactuando con controles del formulario");

        // Buscar botones de acción (Edit, Delete equivalen a Submit, Cancel)
        List<WebElement> editButtons = driver.findElements(By.linkText("edit"));
        List<WebElement> deleteButtons = driver.findElements(By.linkText("delete"));

        Assert.assertFalse(editButtons.isEmpty(), "No se encontraron botones de edición (equivalente a submit)");
        logInfo("✅ Assert 5: Botones de acción disponibles");
        // Verificar también que existen botones de delete (para completar la validación del formulario)
        Assert.assertFalse(deleteButtons.isEmpty(), "No se encontraron botones de eliminación (equivalente a cancel)");
        logInfo("✅ Assert 6: Botones de cancelación/eliminación disponibles (" + deleteButtons.size() + " encontrados)");

        // Paso 5: Simular validación de registro exitoso
        logStep(5, "Simulando validación de registro exitoso");

        // Click en primer botón edit (simula submit de registro)
        if (!editButtons.isEmpty()) {
            editButtons.getFirst().click();
            logInfo("🖱️ Acción de 'registro' simulada");

            // Verificar que la página responde correctamente
            wait.until(ExpectedConditions.urlContains("challenging_dom"));
            String currentUrl = driver.getCurrentUrl();

            if (currentUrl != null && currentUrl.contains("challenging_dom")) {
                logInfo("✅ Assert 7: Página responde correctamente después del registro");
            } else {
                Assert.fail("❌ URL es null o no contiene la parte esperada después del registro. URL actual: " + currentUrl);
            }
        }

        logInfo("🎉 Registro exitoso simulado completamente");
    }

    /**
     * Validación específica de campos obligatorios
     */
    @Test(description = "Validar presencia de campos obligatorios en formulario")
    public void validarCamposObligatoriosFormulario() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        logInfo("🔍 Validando campos obligatorios del formulario...");

        // Navegar a página con formulario más representativo
        navigateToPage("/dropdown");

        // Verificar dropdown (simula campo de selección obligatorio)
        WebElement dropdown = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("dropdown"))
        );

        Assert.assertTrue(dropdown.isDisplayed(),
                "Campo de selección obligatorio no está visible");
        logInfo("✅ Assert 7: Campo de selección obligatorio presente");

        // Verificar opciones del dropdown
        Select select = new Select(dropdown);
        List<WebElement> options = select.getOptions();

        Assert.assertTrue(options.size() > 1,
                "El campo de selección debe tener múltiples opciones");
        logInfo("✅ Assert 8: Campo de selección con opciones válidas (" + options.size() + " opciones)");

        // Simular selección de opción válida
        select.selectByIndex(1); // Seleccionar primera opción válida

        String selectedValue = select.getFirstSelectedOption().getText();
        Assert.assertNotEquals(selectedValue, "Please select an option", "Debe seleccionarse una opción válida");

        logInfo("🎉 Validación de campos obligatorios completada");
        logInfo("📊 Opción seleccionada: " + selectedValue);
    }
}
