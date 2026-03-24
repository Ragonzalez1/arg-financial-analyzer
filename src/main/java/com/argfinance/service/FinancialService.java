package com.argfinance.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FinancialService {
    private static final double COMISION_BROKER = 0.005; // 0.5%

    public void simularInversion(double pesos, double cotizacionMep) {
        double pesosNetos = pesos / (1 + COMISION_BROKER);
        double comision = pesos - pesosNetos;

        BigDecimal dolares = BigDecimal.valueOf(pesosNetos)
                .divide(BigDecimal.valueOf(cotizacionMep), 2, RoundingMode.HALF_UP);

        System.out.println("\n--- SIMULACIÓN DE COMPRA ---");
        System.out.println("Capital Bruto:    $" + String.format("%,.2f", pesos));
        System.out.println("Comisión (0.5%):  $" + String.format("%,.2f", comision));
        System.out.println("Capital Neto:     $" + String.format("%,.2f", pesosNetos));
        System.out.println("----------------------------");
        System.out.println("RESULTADO ESTIMADO: u$s " + dolares);
        System.out.println("----------------------------");
    }
}