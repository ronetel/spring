package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class CurrencyConverterController {


    private static final Map<String, Double> RATES = Map.of(
            "USD", 1.0,
            "EUR", 0.93,
            "RUB", 90.5,
            "JPY", 150.0,
            "GBP", 0.79
    );

    @GetMapping("/currency-converter")
    public String showConverter(Model model) {
        model.addAttribute("currencies", RATES.keySet());
        return "currency-converter";
    }

    @PostMapping("/convert")
    public String convert(
            @RequestParam double amount,
            @RequestParam String from,
            @RequestParam String to,
            Model model) {

        if (!RATES.containsKey(from) || !RATES.containsKey(to)) {
            model.addAttribute("error", "Неизвестная валюта");
            model.addAttribute("currencies", RATES.keySet());
            return "currency-converter";
        }

        double usdAmount = amount / RATES.get(from);
        double result = usdAmount * RATES.get(to);

        model.addAttribute("amount", amount);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("result", String.format("%.2f", result));
        model.addAttribute("currencies", RATES.keySet());
        return "currency-converter";
    }
}