package com.anaclarissi.unit_conveter.model.entities;

import com.anaclarissi.unit_conveter.model.enums.WeightUnitType;

public class UnitWeightConverter {
    private Double value;
    private Double result;
    private WeightUnitType unitConverterFrom;
    private WeightUnitType unitConverterTo;

    public UnitWeightConverter(){};

    public UnitWeightConverter(Double value, Double result, WeightUnitType unitConverterFrom, WeightUnitType unitConverterTo) {
        this.value = value;
        this.result = result;
        this.unitConverterFrom = unitConverterFrom;
        this.unitConverterTo = unitConverterTo;
    }

    public void convert() {
        setResult(convertFromGram(convertToGram(getValue())));
    }

    private Double convertToGram(double value) {

        double result = 0;

        switch (getUnitConverterFrom()) {
            case MILLIGRAM -> result = value / 1000;
            case GRAM -> result = value;
            case KILOGRAM -> result = value * 1000;
            case OUNCE -> result = value * 28.35;
            case POUND -> result = value * 453.59237;
        }

        return result;

    }

    private Double convertFromGram(double value) {

        double result = 0;

        switch (getUnitConverterTo()) {
            case MILLIGRAM -> result = value * 1000;
            case GRAM -> result = value;
            case KILOGRAM -> result = value / 1000;
            case OUNCE -> result = value / 28.35;
            case POUND -> result = value / 453.59237;
        }

        return result;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public WeightUnitType getUnitConverterFrom() {
        return unitConverterFrom;
    }

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }

    public void setUnitConverterFrom(WeightUnitType unitConverterFrom) {
        this.unitConverterFrom = unitConverterFrom;
    }

    public WeightUnitType getUnitConverterTo() {
        return unitConverterTo;
    }

    public void setUnitConverterTo(WeightUnitType unitConverterTo) {
        this.unitConverterTo = unitConverterTo;
    }

}
