package com.anaclarissi.unit_conveter.model.entities;

import com.anaclarissi.unit_conveter.model.enums.LengthUnitType;

public class UnitLengthConverter {

    private Double value;
    private Double result;
    private LengthUnitType unitConverterFrom;
    private LengthUnitType unitConverterTo;

    public UnitLengthConverter(){};

    public UnitLengthConverter(Double value, Double result, LengthUnitType unitConverterFrom, LengthUnitType unitConverterTo) {
        this.value = value;
        this.result = result;
        this.unitConverterFrom = unitConverterFrom;
        this.unitConverterTo = unitConverterTo;
    }

    public void convert() {
        setResult(convertFromMeter(convertToMeter(getValue())));
    }

    private Double convertToMeter(double value) {

        double result = 0;

        switch (getUnitConverterFrom()) {
            case MILLIMETER -> result = value / 1000;
            case CENTIMETER -> result = value / 100;
            case METER -> result = value;
            case KILOMETER -> result = value * 1000;
            case INCH -> result = value / 39.37;
            case FOOT -> result = value / 3.281;
            case YARD -> result = value / 1.094;
            case MILE -> result = value * 1609;
        }

        return result;
    }

    private Double convertFromMeter(double value) {

        double result = 0;

        switch (getUnitConverterTo()) {
            case MILLIMETER -> result = value * 1000;
            case CENTIMETER -> result = value * 100;
            case METER -> result = value;
            case KILOMETER -> result = value / 1000;
            case INCH -> result = value * 39.37;
            case FOOT -> result = value * 3.281;
            case YARD -> result = value * 1.094;
            case MILE -> result = value / 1609;
        }

        return result;

    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public LengthUnitType getUnitConverterFrom() {
        return unitConverterFrom;
    }

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }

    public void setUnitConverterFrom(LengthUnitType unitConverterFrom) {
        this.unitConverterFrom = unitConverterFrom;
    }

    public LengthUnitType getUnitConverterTo() {
        return unitConverterTo;
    }

    public void setUnitConverterTo(LengthUnitType unitConverterTo) {
        this.unitConverterTo = unitConverterTo;
    }

}
