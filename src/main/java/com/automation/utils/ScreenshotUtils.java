package com.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utilidades para tomar evidencias de ejecución de pruebas
 */
public class ScreenshotUtils {

    private static final String SCREENSHOTS_DIR = "screenshots";
    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Captura una screenshot del estado actual del navegador
     * @param driver - WebDriver instance
     * @param testName - nombre del test para el archivo
     * @return ruta del archivo creado
     */
    public static String captureScreenshot(WebDriver driver, String testName) {
        try {
            // Crear directorio si no existe
            createScreenshotsDirectory();

            // Generar nombre de archivo con timestamp
            String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
            String fileName = String.format("%s_%s.png", testName, timestamp);
            String filePath = SCREENSHOTS_DIR + File.separator + fileName;

            // Capturar screenshot
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);

            // Copiar archivo
            Files.copy(sourceFile.toPath(), destFile.toPath());

            System.out.println("📸 Screenshot capturada: " + filePath);
            return filePath;

        } catch (IOException e) {
            System.err.println("❌ Error capturando screenshot: " + e.getMessage());
            return null;
        }
    }

    /**
     * Captura screenshot en caso de error
     * @param driver - WebDriver instance
     * @param testName - nombre del test
     * @param error - descripción del error
     * @return ruta del archivo creado
     */
    public static String captureErrorScreenshot(WebDriver driver, String testName, String error) {
        try {
            createScreenshotsDirectory();

            String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
            String fileName = String.format("ERROR_%s_%s.png", testName, timestamp);
            String filePath = SCREENSHOTS_DIR + File.separator + fileName;

            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);

            Files.copy(sourceFile.toPath(), destFile.toPath());

            System.out.println("🚨 Screenshot de error capturada: " + filePath);
            System.out.println("🔍 Error: " + error);
            return filePath;

        } catch (IOException e) {
            System.err.println("❌ Error capturando screenshot de error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Crear directorio de screenshots si no existe
     */
    private static void createScreenshotsDirectory() {
        try {
            Files.createDirectories(Paths.get(SCREENSHOTS_DIR));
        } catch (IOException e) {
            System.err.println("❌ Error creando directorio de screenshots: " + e.getMessage());
        }
    }

    /**
     * Limpiar screenshots antiguos (opcional)
     * @param daysOld - eliminar archivos más antiguos que X días
     */
    public static void cleanOldScreenshots(int daysOld) {
        // Implementación futura para limpieza automática
        System.out.println("🧹 Función de limpieza de screenshots - Próximamente");
    }
}
