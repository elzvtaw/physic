package com.example.labwork.controller;

import com.example.labwork.model.InterferenceModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;

@Controller
public class RomanController {

    private final InterferenceModel interferenceModel = new InterferenceModel();

    @GetMapping("/page")
    public String showPage(Model model) {
        System.out.println("=== GET /page ===");
        try {
            setDefaultModelAttributes(model);
            System.out.println("Страница успешно загружена");
        } catch (Exception e) {
            System.err.println("ОШИБКА при загрузке страницы: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Ошибка загрузки: " + e.getMessage());
        }
        return "page";
    }

    @GetMapping("/")
    public String redirectToPage() {
        return "redirect:/page";
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam(value = "wavelength", defaultValue = "550") double wavelength,
            @RequestParam(value = "distance", defaultValue = "1.2") double distance,
            @RequestParam(value = "slitWidth", defaultValue = "0.3") double slitWidth,
            @RequestParam(value = "slitNumber", defaultValue = "2") int slitNumber,
            @RequestParam(value = "sourceAngle", defaultValue = "90") double sourceAngle,
            Model model) {

        System.out.println("=== POST /calculate ===");
        System.out.println("Параметры: " + wavelength + ", " + distance + ", " + slitWidth + ", " + slitNumber + ", " + sourceAngle);

        try {
            // Валидация
            validateInput(wavelength, slitNumber, sourceAngle);

            // Добавляем входные параметры в модель
            model.addAttribute("wavelength", wavelength);
            model.addAttribute("distance", distance);
            model.addAttribute("slitWidth", slitWidth);
            model.addAttribute("slitNumber", slitNumber);
            model.addAttribute("sourceAngle", sourceAngle);

            // ВЫЧИСЛЕНИЯ В МОДЕЛИ
            InterferenceModel.CalculationResult result =
                    interferenceModel.calculateAll(wavelength, slitWidth, sourceAngle, slitNumber);

            // Добавляем все результаты в модель
            model.addAttribute("resultIntensity", String.format("%.2f", result.getIntensity()));
            model.addAttribute("resultType", result.getType());
            model.addAttribute("pathDifference", String.format("%.3f", result.getPathDifference()));
            model.addAttribute("sinTheta", String.format("%.4f", result.getSinTheta()));
            model.addAttribute("phaseDiff", String.format("%.2f", result.getPhaseDiff()));
            model.addAttribute("order", String.format("%.3f", result.getOrder()));
            model.addAttribute("isMaximum", result.isMaximum());
            model.addAttribute("isMinimum", result.isMinimum());
            model.addAttribute("maxWavelength", String.format("%.1f", result.getMaxWavelength()));
            model.addAttribute("maxOrder", result.getMaxOrder());
            model.addAttribute("minWavelength", String.format("%.1f", result.getMinWavelength()));
            model.addAttribute("minOrder", result.getMinOrder());
            model.addAttribute("nearbyExtremums", result.getNearbyExtremums());

            System.out.println("Расчет успешно выполнен");

        } catch (Exception e) {
            System.err.println("ОШИБКА при расчете: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Ошибка: " + e.getMessage());

            // Сохраняем введенные значения
            model.addAttribute("wavelength", wavelength);
            model.addAttribute("distance", distance);
            model.addAttribute("slitWidth", slitWidth);
            model.addAttribute("slitNumber", slitNumber);
            model.addAttribute("sourceAngle", sourceAngle);

            // Значения по умолчанию
            setDefaultResultAttributes(model);
        }

        return "page";
    }

    private void setDefaultModelAttributes(Model model) {
        model.addAttribute("wavelength", 550.0);
        model.addAttribute("distance", 1.2);
        model.addAttribute("slitWidth", 0.3);
        model.addAttribute("slitNumber", 2);
        model.addAttribute("sourceAngle", 90.0);
        setDefaultResultAttributes(model);
    }

    private void setDefaultResultAttributes(Model model) {
        model.addAttribute("resultIntensity", "4.00");
        model.addAttribute("resultType", "МАКСИМУМ (m = 1)");
        model.addAttribute("pathDifference", "0.300");
        model.addAttribute("sinTheta", "1.0000");
        model.addAttribute("phaseDiff", "3.14");
        model.addAttribute("order", "1.000");
        model.addAttribute("isMaximum", true);
        model.addAttribute("isMinimum", false);
        model.addAttribute("maxWavelength", "550.0");
        model.addAttribute("maxOrder", 1);
        model.addAttribute("minWavelength", "366.7");
        model.addAttribute("minOrder", 1);
        model.addAttribute("nearbyExtremums", new ArrayList<>());
    }

    private void validateInput(double wavelength, int slitNumber, double sourceAngle) {
        if (wavelength < 380 || wavelength > 780) {
            throw new IllegalArgumentException("Длина волны должна быть в диапазоне 380-780 нм");
        }
        if (slitNumber < 2 || slitNumber > 10) {
            throw new IllegalArgumentException("Количество щелей должно быть от 2 до 10");
        }
        if (sourceAngle < 0 || sourceAngle > 180) {
            throw new IllegalArgumentException("Угол должен быть в диапазоне 0-180°");
        }
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleError(HttpServletRequest req, Exception ex) {
        System.err.println("Глобальная ошибка: " + ex.getMessage());
        ex.printStackTrace();

        ModelAndView mav = new ModelAndView();
        mav.addObject("error", "Системная ошибка: " + ex.getMessage());
        mav.addObject("wavelength", 550.0);
        mav.addObject("distance", 1.2);
        mav.addObject("slitWidth", 0.3);
        mav.addObject("slitNumber", 2);
        mav.addObject("sourceAngle", 90.0);
        mav.addObject("resultIntensity", "4.00");
        mav.addObject("resultType", "МАКСИМУМ (m = 1)");
        mav.addObject("pathDifference", "0.300");
        mav.addObject("sinTheta", "1.0000");
        mav.addObject("phaseDiff", "3.14");
        mav.addObject("order", "1.000");
        mav.addObject("isMaximum", true);
        mav.addObject("isMinimum", false);
        mav.addObject("maxWavelength", "550.0");
        mav.addObject("maxOrder", 1);
        mav.addObject("minWavelength", "366.7");
        mav.addObject("minOrder", 1);
        mav.addObject("nearbyExtremums", new ArrayList<>());
        mav.setViewName("page");

        return mav;
    }
}