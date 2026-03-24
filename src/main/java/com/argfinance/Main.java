package com.argfinance;

import com.argfinance.config.AppConfig;
import com.argfinance.connector.MarketDataConnector;
import com.argfinance.model.MacroContext;
import com.argfinance.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        System.out.println("=======================================");
        System.out.println("   ARG-FINANCIAL v3.0 | HOLD & VALUE   ");
        System.out.println("=======================================");

        AppConfig config = new AppConfig();
        MarketDataConnector connector = new MarketDataConnector();

        System.out.println("[1/2] Consultando MEP en tiempo real...");
        double mep = connector.fetchMepRealTime();
        if (mep <= 0) mep = config.getDouble("macro.dolar.mep");

        System.out.println("[2/2] Consultando Volatilidad Global (VIX)...");
        double riesgo = connector.fetchGlobalRiskIndex();

        MacroContext context = new MacroContext(
                config.getDouble("macro.ipc.mensual"),
                riesgo,
                mep
        );

        new ConsoleUI(context).iniciar();
    }
}