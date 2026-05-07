package com.codecool.galacticcargo;

import com.codecool.galacticcargo.cargo.Cargo;
import com.codecool.galacticcargo.cargo.CargoType;
import com.codecool.galacticcargo.cargo.Volume;
import com.codecool.galacticcargo.storage.SecurityClassification;
import com.codecool.galacticcargo.storage.StorageUnit;

import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
        Cargo foodSupplies = new Cargo("Food supplies", CargoType.STANDARD, Volume.SMALL);
        Cargo alienArtifact = new Cargo("Alien artifact", CargoType.VALUABLE, Volume.MEDIUM);
        Cargo toxicSamples = new Cargo("Toxic samples", CargoType.BIOHAZARDOUS, Volume.LARGE);

        StorageUnit secureStorage = new StorageUnit(3, new ArrayList<>(), SecurityClassification.SECURE);

        System.out.println("Secure storage max capacity: " + secureStorage.getRemainingCapacity());
        System.out.println("Can store food supplies: " + secureStorage.canStore(foodSupplies));
        System.out.println("Added food supplies: " + secureStorage.addCargo(foodSupplies));
        System.out.println("Remaining capacity after food: " + secureStorage.getRemainingCapacity());

        System.out.println("Can store alien artifact: " + secureStorage.canStore(alienArtifact));
        System.out.println("Added alien artifact: " + secureStorage.addCargo(alienArtifact));
        System.out.println("Remaining capacity after artifact: " + secureStorage.getRemainingCapacity());

        System.out.println("Can store toxic samples in secure storage: " + secureStorage.canStore(toxicSamples));
        System.out.println("Added toxic samples: " + secureStorage.addCargo(toxicSamples));
        System.out.println("Final remaining capacity: " + secureStorage.getRemainingCapacity());
    }
}
