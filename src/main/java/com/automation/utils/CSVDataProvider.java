package com.automation.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Utilidad para cargar datos desde archivos CSV ubicados en src/test/resources
 */

public class CSVDataProvider {

    /**
     * @param csvResourcePath - ruta del archivo CSV desde la raíz de resources
     * @return Array de datos para TestNG DataProvider
     */
    public static Object[][] readCSVData(String csvResourcePath) {
        List<Object[]> data = new ArrayList<>();

        try(InputStream is = CSVDataProvider.class.getClassLoader().getResourceAsStream(csvResourcePath);
            CSVReader reader = new CSVReader(new InputStreamReader(Objects.requireNonNull(is), StandardCharsets.UTF_8))) {

            List<String[]> records = reader.readAll();

            // Saltar la línea de encabezado (header)
            records.removeFirst();

            for (String[] record : records) {
                // Convertir cada 'string' del registro a un 'Object' para el DataProvider
                Object[] row = new Object[record.length];
                for (int i = 0; i < record.length; i++) {
                    String value = record[i].trim();
                    // Intentar convertir a booleano si aplica
                    if ("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
                        row[i] = Boolean.parseBoolean(value);
                    } else {
                        row[i] = value;
                    }
                }
                data.add(row);
            }
            System.out.println("✅ Archivo CSV cargado: " + csvResourcePath + " (" + data.size() + " registros)");

        } catch (IOException | CsvException | NullPointerException e) {
            System.err.println("❌ Error leyendo archivo CSV: " + csvResourcePath + ". " + e.getMessage());
            // En caso de error, devolvemos un array vacío para que el test falle con un mensaje claro.
            return new Object[0][0];
        }

        return data.toArray(new Object[0][]);
    }
}
