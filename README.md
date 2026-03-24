# 🚀 Arg-Financial-Analyzer v3.0

Analizador de inversiones para el contexto argentino con enfoque en **Buy & Hold**. Desarrollado como parte de mi portfolio de **QA Automation**.

## 🛠️ Funcionalidades
- **Sincronización Real-Time**: Consulta el VIX (Riesgo Global) vía Yahoo Finance y el Dólar MEP vía Ámbito Financiero.
- **Análisis Técnico**: Identifica zonas de Soporte y Resistencia para el MEP.
- **Análisis Fundamental**: Cruza datos de inflación (IPC) para sugerir coberturas.
- **Estrategia DCA**: Sugiere compras escalonadas para promediar precios.

## 📊 Integraciones (APIs)
1. **Yahoo Finance**: Índice de volatilidad VIX.
2. **Ámbito / DolarApi**: Cotizaciones locales.
3. **Argentina Datos**: Noticias financieras para contexto macro.

## 📂 Estructura del Proyecto
- `connector/`: Lógica de consumo de APIs Rest.
- `engine/`: Motor de decisiones financieras (AT/AF).
- `model/`: Estructuras de datos (POJOs).
- `ui/`: Interfaz de consola interactiva.

---
**Contacto:** [Ragonzalez1](https://github.com/Ragonzalez1)