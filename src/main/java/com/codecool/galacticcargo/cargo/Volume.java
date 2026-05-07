package com.codecool.galacticcargo.cargo;

public enum Volume {
    SMALL(1),
    MEDIUM(2),
    LARGE(3);

    private final int size;

    Volume(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }
}
