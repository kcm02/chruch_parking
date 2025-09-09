package com.beloved.parking.domain;

import com.beloved.parking.dto.CarOwnerDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "차량번호는 필수입니다.")
    @Size(max = 20)
    private String carNumber;

    @NotBlank(message = "이름은 필수입니다.")
    @Size(min = 2, max = 20)
    private String name;

    @Size(max = 50)
    private String position;

    @NotBlank(message = "휴대폰번호는 필수입니다.")
    @Pattern(regexp = "^\\d{2,3}-\\d{3,4}-\\d{4}$")
    private String phoneNumber;

    private int memberId;

    @NotBlank(message = "성별은 필수입니다.")
    @Pattern(regexp = "남|여", message = "성별은 남성 또는 여성만 가능합니다.")
    private String gender;

    // DTO 변환용 Factory Method
    public static CarOwner fromDto(CarOwnerDto dto) {
        return CarOwner.builder()
                .carNumber(dto.getCarNumber())
                .name(dto.getName())
                .position(dto.getPosition())
                .phoneNumber(dto.getPhoneNumber())
                .memberId(dto.getMemberId())
                .gender(dto.getGender())
                .build();
    }

    public void updateInfoFromExcel(String carNumber, String name, String position, Integer memberId, String gender, String phoneNumber) {
        this.carNumber = carNumber;
        this.name = name;
        this.position = position;
        this.memberId = memberId;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }
}
