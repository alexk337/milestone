package com.codecool.galacticcargo.storage;

import com.codecool.galacticcargo.cargo.CargoType;
import com.codecool.galacticcargo.cargo.Cargo;
import java.util.List;

public class StorageUnit {
    private final SecurityClassification securityClassification;
    private final int maxCapacity;
    private final List<Cargo> listOfCargo;

    public StorageUnit(int maxCapacity, List<Cargo> listOfCargo, SecurityClassification securityClassification) {
        this.maxCapacity = maxCapacity;
        this.listOfCargo = listOfCargo;
        this.securityClassification = securityClassification;
    }

    public int getUsedCapacity() {
        int usedCapacity = 0;
        for(Cargo cargo : listOfCargo) {
            usedCapacity += cargo.getVolume().getSize();
        }
        return usedCapacity;
    }
    public int getRemainingCapacity() {
        return maxCapacity - getUsedCapacity();
    }
    public boolean canStore(Cargo cargo) {
        boolean allowedType = switch (securityClassification) {
            case SECURE -> cargo.getType() == CargoType.STANDARD || cargo.getType() == CargoType.VALUABLE;
            case BIOHAZARD -> cargo.getType() == CargoType.BIOHAZARDOUS;
            case CRYOGENIC -> cargo.getType() == CargoType.CRYOGENIC;
        };
        boolean hasEnoughCapacity = cargo.getVolume().getSize() <= getRemainingCapacity();
        return allowedType && hasEnoughCapacity;
    }
    public boolean addCargo(Cargo cargo) {
        if(canStore(cargo)) {
            listOfCargo.add(cargo);
            return true;
        }
        return false;
    }
}
