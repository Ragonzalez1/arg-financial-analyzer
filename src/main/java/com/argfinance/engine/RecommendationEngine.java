package com.argfinance.engine;

import com.argfinance.model.MacroContext;

public class RecommendationEngine {

    public void imprimirSugerencia(MacroContext context) {
        double mep = context.getMep();
        double vix = context.getGeoRisk();
        double ipc = context.getIpc();

        System.out.println("\n====================================================");
        System.out.println("   REPORTE DE ESTRATEGIA: COMPRAR Y MANTENER (HOLD) ");
        System.out.println("====================================================");

        // --- SECCIÓN 1: ANÁLISIS TÉCNICO ---
        System.out.println("[ANÁLISIS TÉCNICO - CUÁNDO ENTRAR]");
        if (mep > 1430) {
            System.out.println(" ➤ DÓLAR MEP: En zona de Resistencia. El precio está 'caro' hoy.");
            System.out.println("    Sugerencia: No compres todo hoy. Hacé DCA (compras en 3 partes).");
        } else {
            System.out.println(" ➤ DÓLAR MEP: En zona de Soporte/Acumulación ($" + mep + "). Buen punto de entrada.");
        }

        if (vix > 7.0) {
            System.out.println(" ➤ VIX (PÁNICO): Alto. Las acciones en USA están en oferta por miedo.");
        }

        // --- SECCIÓN 2: CARTERA RECOMENDADA (EL 'QUÉ') ---
        System.out.println("\n[CARTERA SUGERIDA PARA TU MILLÓN]");

        // Opción A: Bajo Riesgo (Cobertura pura)
        System.out.println("\n1. COBERTURA PURA (Perfil Conservador):");
        System.out.println("   - 100% Dólar MEP. Guardar en caja de ahorro o bajo el colchón.");
        System.out.println("   - Objetivo: Mantener poder de compra frente al peso.");

        // Opción B: Crecimiento (Perfil Moderado - Cedears)
        System.out.println("\n2. CRECIMIENTO CEDEARs (Perfil Moderado):");
        if (vix > 7.0) {
            System.out.println("   - 40% SPY (S&P 500): Las 500 empresas más grandes de USA.");
            System.out.println("   - 30% KO (Coca-Cola) o WMT (Walmart): Empresas que pagan dividendos y son estables.");
            System.out.println("   - 30% AAPL (Apple) o GOOGL (Google): Dominio tecnológico.");
        } else {
            System.out.println("   - Priorizar CEDEARs de Valor (WMT, PG, JNJ) porque el mercado está caro.");
        }

        // Opción C: Contra-Cíclico (Si hay guerra o crisis mundial)
        if (vix > 8.0) {
            System.out.println("\n3. REFUGIO DE VALOR (Escenario de Crisis):");
            System.out.println("   - Comprar CEDEAR de GOLD (Barrick Gold). El oro sube cuando el mundo tiembla.");
        }

        // --- SECCIÓN 3: FUNDAMENTAL ---
        System.out.println("\n[ANÁLISIS FUNDAMENTAL]");
        System.out.println(" ➤ IPC de " + ipc + "% detectado. Cualquier opción es mejor que el Peso.");
        System.out.println(" ➤ Conclusión: El mercado premia la paciencia. Mantené mínimo 6-12 meses.");
        System.out.println("====================================================\n");
    }
}