package com.example.primenest.facility;

public enum FacilityType {

    WIFI("Wifi"),
    SWIMMING_POOL("Swimming Pool"),
    AIR_CONDITIONING("Air Conditioning");

    private final String displayName;

    FacilityType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}