package com.codecool.galacticcargo.cargo;

public class Cargo {
    private final String designation;
    private final CargoType type;
    private final Volume volume;

    public Cargo(String designation, CargoType type, Volume volume) {
        this.designation = designation;
        this.type = type;
        this.volume = volume;
    }

    public String getDesignation() {
        return designation;
    }

    public CargoType getType() {
        return type;
    }

    public Volume getVolume() {
        return volume;
    }
    public boolean isHazardous() {
        return type.isHazardous();
    }
}
