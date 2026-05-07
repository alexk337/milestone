package com.codecool.galacticcargo.cargo;

public enum CargoType {
    STANDARD(false),
    VALUABLE(false),
    BIOHAZARDOUS(true),
    CRYOGENIC(false);

    private final boolean hazardous;

    CargoType(boolean hazardous) {
        this.hazardous = hazardous;
    }

    public boolean isHazardous() {
        return hazardous;
    }
}