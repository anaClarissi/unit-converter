package com.anaclarissi.unit_conveter.model.enums;

public enum WeightUnitType {
    MILLIGRAM("Milligram","mg"),
    GRAM("Gram","g"),
    KILOGRAM("Kilogram","kg"),
    OUNCE("Ounce","oz"),
    POUND("Pound","lb");

    private final String value;

    private final String label;

    WeightUnitType(String value,String label) {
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
