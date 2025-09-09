package com.beloved.parking.controller;

import com.beloved.parking.domain.CarOwner;
import com.beloved.parking.dto.CarOwnerDto;
import com.beloved.parking.service.ParkingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService service;

    // 차량 등록
    @GetMapping("register")
    public String registerPage(Model model) {
        model.addAttribute("carOwnerDto", new CarOwnerDto());
        return "register";
    }

    @PostMapping("register")
    public String registerCar(@Valid @ModelAttribute("carOwnerDto") CarOwnerDto dto,
            BindingResult result) {
        if (result.hasErrors()) {
            return "register";
        }

        try {
            service.registerCar(dto);
        } catch (IllegalArgumentException e) {
            result.rejectValue("carNumber", "error.carOwnerDto", e.getMessage());
            return "register";
        }

        return "redirect:/search";
    }

    // 차량 검색
    @GetMapping("search")
    public String searchPage() {
        return "search";
    }

    @PostMapping("search")
    public String searchCar(@RequestParam String carNumber, Model model) {
        CarOwner owner = service.findByCarNumber(carNumber).orElse(null);
        model.addAttribute("owner", owner);
        model.addAttribute("carNumber", carNumber);
        return "search";
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/search";
    }

}
