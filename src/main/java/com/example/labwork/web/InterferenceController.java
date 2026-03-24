package com.example.interference.controller;

import com.example.interference.model.InterferenceParams;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class InterferenceController {

    // Главная страница
    @GetMapping("/")
    public String index(Model model) {
        // Передаем начальные значения в HTML
        model.addAttribute("wavelength", 550);
        model.addAttribute("distance", 1.2);
        model.addAttribute("slitWidth", 0.3);
        model.addAttribute("slitNumber", 2);
        model.addAttribute("sourceAngle", 90);
        model.addAttribute("resultIntensity", 1.00);
        model.addAttribute("resultType", "центральный максимум");
        model.addAttribute("errorMessage", "");
        return "index"; // Шаблон index.html
    }

    // API для сохранения результатов (если нужно)
    @PostMapping("/api/calculate")
    @ResponseBody
    public String calculate(@RequestBody InterferenceParams params) {
        // Здесь можно сохранить в БД или обработать
        System.out.println("Получены параметры: " + params.getWavelength() + " нм, "
                + params.getSlitNumber() + " щелей");
        return "OK";
    }
}