package com.beloved.parking.service;

import com.beloved.parking.domain.CarOwner;
import com.beloved.parking.repository.ParkingRepository;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ExcelService {

    private final ParkingRepository parkingRepository;

    @Transactional
    public int saveExcelToDb(MultipartFile file) throws Exception {
        int savedCount = 0;

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);

            if(sheet == null) {
                throw new Exception("엑셀 시트가 없습니다.");
            }

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // 헤더 스킵

                String carNumber = getCellStringValue(row.getCell(0)).replaceAll("\\s+", "");
                String name = getCellStringValue(row.getCell(1));
                String position = getCellStringValue(row.getCell(2));
                int memberId = Integer.parseInt(getCellStringValue(row.getCell(3)));
                String gender = getCellStringValue(row.getCell(4));
                String phoneNumberRaw = row.getCell(5).getStringCellValue().replaceAll("\\s+", "");
                // 하이픈 없는 경우 추가
                String phoneNumber = phoneNumberRaw;
                if (!phoneNumberRaw.contains("-") && phoneNumberRaw.length() >= 10) {
                    phoneNumber = phoneNumberRaw.replaceFirst("(\\d{2,3})(\\d{3,4})(\\d{4})", "$1-$2-$3");
                }

                CarOwner owner = new CarOwner();
                owner.updateInfoFromExcel(carNumber, name, position, memberId, gender, phoneNumber);

                parkingRepository.save(owner);
                savedCount++;
            }
        }

        return savedCount;
    }

    // 셀 타입 구분 없이 문자열로 반환
    private String getCellStringValue(Cell cell) {
        if(cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue()); // 소수점 없애고 long
                }
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            case BLANK: return "";
            default: return "";
        }
    }
}
