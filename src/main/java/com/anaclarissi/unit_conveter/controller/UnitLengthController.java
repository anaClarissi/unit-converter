package com.anaclarissi.unit_conveter.controller;

import com.anaclarissi.unit_conveter.model.entities.UnitLengthConverter;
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
@RequestMapping("/length")
public class UnitLengthController {

    @GetMapping({"", "/"})
    public String showLengthPage(Model model) {
        model.addAttribute("unitConverter", new UnitLengthConverter());
        return "length/LengthIndex";
    }

    @PostMapping({"", "/"})
    public String convertLength(@Valid @ModelAttribute("unitConverter") UnitLengthConverter unitLengthConverter, BindingResult result) {

        if (result.hasErrors()) {
            return "length/LengthIndex";
        }

        if (unitLengthConverter.getValue() == null) {
            result.addError(new FieldError("unitLengthConverter", "value", "The value is required"));
            return "length/LengthIndex";
        }

        unitLengthConverter.convert();

        return "length/LengthIndex";

    }

}
