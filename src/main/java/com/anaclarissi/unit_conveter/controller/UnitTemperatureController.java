package com.anaclarissi.unit_conveter.controller;

import com.anaclarissi.unit_conveter.model.entities.UnitTemperatureConverter;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/temperature")
public class UnitTemperatureController {

    @GetMapping({"", "/"})
    public String showTemperaturePage(Model model) {
        model.addAttribute("unitConverter", new UnitTemperatureConverter());
        return "temperature/TemperatureIndex";
    }

    @PostMapping({"", "/"})
    public String convertTemperature(@Valid @ModelAttribute("unitConverter") UnitTemperatureConverter unitTemperatureConverter, BindingResult result) {

        if (result.hasErrors()) {
            return "temperature/TemperatureIndex";
        }

        if (unitTemperatureConverter.getValue() == null) {
            result.addError(new FieldError("unitTemperatureConverter", "value", "The value is required"));
            return "temperature/TemperatureIndex";
        }

        unitTemperatureConverter.convert();

        return "temperature/TemperatureIndex";

    }

}
