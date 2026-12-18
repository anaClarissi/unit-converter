package com.anaclarissi.unit_conveter.model.enums;

public enum LengthUnitType {
    MILLIMETER("Millimeter","mm"),
    CENTIMETER("Centimeter","cm"),
    METER("Meter","m"),
    KILOMETER("Kilometer","km"),
    INCH("Inch","in"),
    FOOT("Foot","ft"),
    YARD("Yard","yd"),
    MILE("Mile","mi");

    private final String value;
    private final String label;

    LengthUnitType(String value,String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() {
        return this.value;
    }

    public String getLabel() {
        return this.label;
    }

}
