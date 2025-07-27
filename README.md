# Suite de Automatización Funcional - 1

## 🎯 Objetivo
Comprender los fundamentos de Selenium y validar la instalación del entorno.

## 📁 Estructura del Proyecto

```
functional-automation/
├── src/
│   ├── main/java/
│   └── test/
│       ├── java/
│       │   └── com/automation/
│       │       ├── base/
│       │       │   └── BaseTest.java
│       │       └── tests/
│       │           └── FirstTests.java
│       └── resources/
│           └── testng.xml
├── pom.xml
└── README.md
```

## 🔧 Configuración Inicial

### 1. Crear el proyecto en IntelliJ IDEA
1. File → New → Project
2. Seleccionar "Maven"
3. Configurar:
   - GroupId: `com.automation`
   - ArtifactId: `functional-automation`
   - Version: `1.0-SNAPSHOT`

### 2. Copiar los archivos
- Reemplazar el contenido de `pom.xml` con el proporcionado
- Crear la estructura de carpetas
- Copiar las clases Java en sus respectivas ubicaciones
- Agregar el archivo `testng.xml` en `src/test/resources/`

### 3. Importar dependencias
```bash
# En la terminal de IntelliJ o desde línea de comandos:
mvn clean install
```

## 🚀 Ejecución de Pruebas

### Opción 1: Desde IntelliJ IDEA
1. Click derecho en `testng.xml`
2. Seleccionar "Run"

### Opción 2: Desde línea de comandos
```bash
# Ejecutar todas las pruebas
mvn test

# Ejecutar con un navegador específico
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
```

### Opción 3: Ejecutar clase individual
1. Click derecho en `FirstTests.java`
2. Seleccionar "Run 'FirstTests'"

## 📊 Pruebas Incluidas

### 1. `validarAperturaNavegadorYTitulo()`
- **Objetivo**: Validar que el navegador se abra correctamente
- **Validaciones**: Título de la página
- **Resultado esperado**: "The Internet"

### 2. `validarElementosEnPaginaPrincipal()`
- **Objetivo**: Verificar elementos clave en la página principal
- **Validaciones**: Presencia de texto específico
- **Elementos verificados**: Welcome message, Form Authentication link

### 3. `navegarAPaginaAutenticacion()`
- **Objetivo**: Navegar a la página de login
- **Validaciones**: Elementos del formulario de login
- **Elementos verificados**: campos username y password

## 🔍 Conceptos Aprendidos

### 1. **WebDriverManager**
- Gestión automática de drivers (Chrome, Firefox)
- No necesidad de descargar drivers manualmente

### 2. **Patrón de Herencia**
- `BaseTest`: Clase base con configuración común
- Reutilización de código en todas las pruebas

### 3. **TestNG Annotations**
- `@BeforeMethod`: Configuración antes de cada prueba
- `@AfterMethod`: Limpieza después de cada prueba
- `@Parameters`: Parametrización de navegadores

### 4. **Configuraciones del Driver**
- Maximizar ventana
- Timeouts implícitos
- Timeout de carga de página

## ✅ Métricas Alcanzadas

- ✅ **Mínimo 1 prueba ejecutada con éxito**: 3 pruebas implementadas
- ✅ **Navegador configurado**: Chrome (Firefox preparado)
- ✅ **Validación de título**: Implementada
- ✅ **Estructura base**: Lista para expansión

## 🐛 Solución de Problemas Comunes

### Error: "Driver not found"
```bash
# Solución: WebDriverManager se encarga automáticamente
# Verificar conexión a internet para descarga de drivers
```

### Error: "Browser not supported"
```bash
# Verificar que el parámetro browser sea "chrome" o "firefox"
# En testng.xml: <parameter name="browser" value="chrome"/>
```

### Error: "Page not loading"
```bash
# Verificar conexión a internet
# The Internet (herokuapp.com) debe estar accesible
```

## 📚 Recursos Adicionales

- [Selenium Documentation](https://selenium.dev/documentation/)
- [TestNG Documentation](https://testng.org/doc/)
- [WebDriverManager GitHub](https://github.com/bonigarcia/webdrivermanager)