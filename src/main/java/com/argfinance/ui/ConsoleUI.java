package com.argfinance.ui;

import com.argfinance.connector.MarketDataConnector;
import com.argfinance.engine.RecommendationEngine;
import com.argfinance.model.MacroContext;
import java.util.Scanner;

public class ConsoleUI {
    private MacroContext context;
    private final RecommendationEngine engine = new RecommendationEngine();
    private final MarketDataConnector connector = new MarketDataConnector();
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(MacroContext context) { this.context = context; }

    public void iniciar() {
        System.out.println("\n[VALIDACIÓN] MEP en mercado: $" + context.getMep());
        System.out.print("¿Es correcto? [S] / [N] Manual: ");
        if (scanner.nextLine().toUpperCase().equals("N")) {
            System.out.print("➤ MEP Manual: ");
            try {
                double manualMep = Double.parseDouble(scanner.nextLine().replace(",", "."));
                context = new MacroContext(context.getIpc(), context.getGeoRisk(), manualMep);
            } catch (Exception e) { System.out.println("Formato inválido."); }
        }

        String cmd = "";
        while (!cmd.equals("EXIT")) {
            System.out.print("\n[SUGGEST | NEWS | STATUS | EXIT] > ");
            cmd = scanner.nextLine().toUpperCase();
            switch (cmd) {
                case "SUGGEST": engine.imprimirSugerencia(context); break;
                case "NEWS": connector.fetchLatestNews(); break;
                case "STATUS":
                    System.out.printf(">>> VIX: %.1f | MEP: $%.2f | IPC: %.1f%%\n",
                            context.getGeoRisk(), context.getMep(), context.getIpc());
                    break;
            }
        }
    }
}