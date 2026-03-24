package com.argfinance.config;

import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private Properties props = new Properties();

    public AppConfig() {
        // 1. Intentamos cargar desde el Classpath (Carpeta Resources)
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            if (is != null) {
                props.load(is);
                System.out.println("[INFO] Archivo application.properties detectado y cargado.");
            } else {
                System.out.println("[WARNING] No se encontro el archivo en resources. Activando modo failover.");
            }
        } catch (Exception e) {
            System.out.println("[ERROR] Error al leer el archivo: " + e.getMessage());
        }
    }

    /**
     * Obtiene un valor numerico.
     * Si la clave no existe o el archivo fallo, devuelve valores hardcodereados de Marzo 2026.
     */
    public double getDouble(String key) {
        // Limpiamos la clave por si viene con espacios invisibles
        String cleanKey = key.trim();
        String value = props.getProperty(cleanKey);

        // LOGICA DE REPROCESAMIENTO (Si el valor es nulo o vacio)
        if (value == null || value.trim().isEmpty()) {
            System.out.println("[DEBUG] Clave '" + cleanKey + "' no leida del archivo. Aplicando valor de contingencia.");

            // Valores de rescate (Hardcoded) para que el STATUS y CALC funcionen siempre
            if (cleanKey.contains("mep")) return 1425.0;
            if (cleanKey.contains("ipc")) return 2.7;
            if (cleanKey.contains("riesgo")) return 8.4;

            return 0.0;
        }

        try {
            // Limpiamos tambien el valor por si hay espacios en el .properties
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Formato numerico invalido para '" + cleanKey + "': " + value);
            // Si el formato falla (ej: tiene una letra), tambien rescatamos el valor
            if (cleanKey.contains("mep")) return 1425.0;
            return 0.0;
        }
    }
}