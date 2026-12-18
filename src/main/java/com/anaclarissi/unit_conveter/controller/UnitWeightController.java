package com.anaclarissi.unit_conveter.controller;

import com.anaclarissi.unit_conveter.model.entities.UnitWeightConverter;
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
@RequestMapping("/weight")
public class UnitWeightController {

    @GetMapping({"", "/"})
    public String showWeightPage(Model model) {
        model.addAttribute("unitConverter", new UnitWeightConverter());
        return "weight/WeightIndex";
    }

    @PostMapping({"", "/"})
    public String convertWeight(@Valid @ModelAttribute("unitConverter") UnitWeightConverter unitWeightConverter, BindingResult result) {

        if (result.hasErrors()) {
            return "weight/WeightIndex";
        }

        if (unitWeightConverter.getValue().isNaN()) {
            result.addError(new FieldError("unitConverter", "value", "This field is required"));
        }

        unitWeightConverter.convert();

        System.out.println(unitWeightConverter.getResult());

        return "weight/WeightIndex";

    }

}
