package com.argfinance.model;

public class MacroContext {
    private final double ipc;
    private final double geoRisk;
    private final double mep;

    public MacroContext(double ipc, double geoRisk, double mep) {
        this.ipc = ipc;
        this.geoRisk = geoRisk;
        this.mep = mep;
    }

    public double getIpc() { return ipc; }
    public double getGeoRisk() { return geoRisk; }
    public double getMep() { return mep; }
}