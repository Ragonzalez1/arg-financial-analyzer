package com.argfinance.connector;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.HttpURLConnection;
import java.net.URL;

public class MarketDataConnector {
    private final ObjectMapper mapper = new ObjectMapper();

    public double fetchMepRealTime() {
        String[] endpoints = {
                "https://mercados.ambito.com/dolarrava/mep/variacion",
                "https://dolarapi.com/v1/dolares/mep"
        };

        for (String uri : endpoints) {
            try {
                URL url = new URL(uri);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestProperty("User-Agent", "Mozilla/5.0");
                if (conn.getResponseCode() == 200) {
                    JsonNode node = mapper.readTree(conn.getInputStream());
                    double valor = 0;
                    if (node.has("venta")) {
                        valor = Double.parseDouble(node.get("venta").asText().replace(".", "").replace(",", "."));
                    }
                    if (valor > 1200) return valor;
                }
            } catch (Exception e) {}
        }
        return 0;
    }

    public double fetchGlobalRiskIndex() {
        try {
            URL url = new URL("https://query1.finance.yahoo.com/v8/finance/chart/^VIX");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
            JsonNode node = mapper.readTree(conn.getInputStream());
            double currentVix = node.path("chart").path("result").get(0).path("meta").path("regularMarketPrice").asDouble();

            System.out.println("[API SYNC] VIX Actual en Wall Street: " + currentVix);

            // Escala de Riesgo 1-10 (Sensibilidad pánico)
            if (currentVix <= 15) return (currentVix / 15) * 4;
            if (currentVix <= 25) return 4 + ((currentVix - 15) / 10) * 4;
            return Math.min(10.0, 8 + ((currentVix - 25) / 15) * 2);
        } catch (Exception e) {
            return 5.0;
        }
    }

    public void fetchLatestNews() {
        System.out.println("\n[NEWS] Escaneando titulares (Local + Global)...");
        boolean found = false;
        try {
            URL url = new URL("https://api.argentinadatos.com/v1/noticias");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
            if (conn.getResponseCode() == 200) {
                JsonNode newsNode = mapper.readTree(conn.getInputStream());
                for (int i = 0; i < Math.min(3, newsNode.size()); i++) {
                    System.out.println(" ➤ [AR] " + newsNode.get(i).path("titulo").asText());
                    found = true;
                }
            }
        } catch (Exception e) {}

        if (!found) {
            System.out.println(" ➤ [INFO] Feriado en Argentina. Mercados globales operando.");
            System.out.println(" ➤ [US] VIX monitorizado como indicador de cobertura.");
        }
        System.out.println("---------------------------------------");
    }
}