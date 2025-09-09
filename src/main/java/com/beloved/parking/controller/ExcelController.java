package com.beloved.parking.controller;

import com.beloved.parking.service.ExcelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class ExcelController {

    private final ExcelService excelService;

    @PostMapping("/uploadExcel")
    public String uploadExcel(MultipartFile file, RedirectAttributes redirectAttributes) {
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "파일을 선택해주세요.");
            return "redirect:/search";
        }

        try {
            excelService.saveExcelToDb(file);
            redirectAttributes.addFlashAttribute("message", "엑셀 업로드 완료!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "업로드 실패: " + e.getMessage());
        }

        return "search";
    }

}
