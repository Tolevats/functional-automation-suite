package com.automation.tests;

import com.automation.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Primera clase de pruebas para validar la configuración del entorno
 * Lección 1: Selenium y automatización funcional
 */
public class FirstTests extends BaseTest {

    /**
     * Prueba básica: Apertura del navegador y validación de título
     * Esta prueba valida que:
     * 1. El navegador se abra correctamente
     * 2. La página se cargue
     * 3. El título sea el esperado
     */
    @Test(description = "Validar apertura de navegador y título de página")
    public void validarAperturaNavegadorYTitulo() {
        // Navegar a la página principal
        navigateToPage("");

        // Obtener el título actual de la página
        String tituloActual = driver.getTitle();
        String tituloEsperado = "The Internet";

        // Imprimir información para seguimiento
        System.out.println("📋 Título actual: " + tituloActual);
        System.out.println("📋 Título esperado: " + tituloEsperado);

        // Validar que el título sea correcto
        Assert.assertEquals(tituloActual, tituloEsperado,
                "El título de la página no coincide con el esperado");

        System.out.println("✅ Prueba exitosa: El navegador se abrió y el título es correcto");
    }

    /**
     * Prueba adicional: Validar que la página contenga elementos esperados
     */
    @Test(description = "Validar presencia de elementos en la página principal")
    public void validarElementosEnPaginaPrincipal() {
        // Navegar a la página principal
        navigateToPage("");

        // Validar que la página contenga el texto esperado
        String contenidoPagina = driver.getPageSource();

        // Verificar que contiene algunos elementos esperados
        Assert.assertTrue(contenidoPagina.contains("Welcome to the-internet"),
                "La página no contiene el mensaje de bienvenida esperado");

        Assert.assertTrue(contenidoPagina.contains("Form Authentication"),
                "La página no contiene el enlace a Form Authentication");

        System.out.println("✅ Prueba exitosa: Los elementos esperados están presentes");
    }

    /**
     * Prueba de navegación: Acceder a la página de autenticación
     */
    @Test(description = "Navegar a la página de autenticación de formularios")
    public void navegarAPaginaAutenticacion() {
        // Navegar a la página de autenticación
        navigateToPage("/login");

        // Validar que estamos en la página correcta
        String tituloActual = driver.getTitle();
        Assert.assertEquals(tituloActual, "The Internet",
                "No se navegó correctamente a la página de autenticación");

        // Validar que contiene elementos de login
        String contenidoPagina = driver.getPageSource();
        Assert.assertTrue(contenidoPagina.contains("Login Page"),
                "La página no contiene el encabezado de Login Page");

        Assert.assertTrue(contenidoPagina.contains("username"),
                "La página no contiene el campo de username");

        Assert.assertTrue(contenidoPagina.contains("password"),
                "La página no contiene el campo de password");

        System.out.println("✅ Prueba exitosa: Navegación a página de autenticación completada");
    }
}