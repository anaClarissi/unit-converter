package com.anaclarissi.unit_conveter.model.entities;

import com.anaclarissi.unit_conveter.model.enums.TemperatureUnitType;

public class UnitTemperatureConverter {

    private Double value;
    private Double result;
    private TemperatureUnitType unitConverterFrom;
    private TemperatureUnitType unitConverterTo;

    public UnitTemperatureConverter(){};

    public UnitTemperatureConverter(Double value, Double result, TemperatureUnitType unitConverterFrom, TemperatureUnitType unitConverterTo) {
        this.value = value;
        this.result = result;
        this.unitConverterFrom = unitConverterFrom;
        this.unitConverterTo = unitConverterTo;
    }

    public void convert() {
        setResult(convertFromCelsius(convertToCelsius(getValue())));
    }

    private Double convertToCelsius(double value) {

        double result = 0;

        switch (getUnitConverterFrom()) {
            case CELSIUS -> result = value;
            case FAHRENHEIT -> result = (value - 32.0) * (5.0 / 9.0);
            case KELVIN -> result = value - 273.15;
        }

        return result;
    }

    private Double convertFromCelsius(double value) {

        double result = 0;

        switch (getUnitConverterTo()) {
            case CELSIUS -> result = value;
            case FAHRENHEIT -> result = (value * (9.0 / 5.0)) + 32.0;
            case KELVIN -> result = value + 273.15;
        }

        return result;

    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public TemperatureUnitType getUnitConverterFrom() {
        return unitConverterFrom;
    }

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }

    public void setUnitConverterFrom(TemperatureUnitType unitConverterFrom) {
        this.unitConverterFrom = unitConverterFrom;
    }

    public TemperatureUnitType getUnitConverterTo() {
        return unitConverterTo;
    }

    public void setUnitConverterTo(TemperatureUnitType unitConverterTo) {
        this.unitConverterTo = unitConverterTo;
    }

}
