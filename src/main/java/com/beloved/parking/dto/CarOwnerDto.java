package com.beloved.parking.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarOwnerDto {

    @NotBlank(message = "차량번호는 필수입니다.")
    @Size(max = 20)
    private String carNumber;

    @NotBlank(message = "이름은 필수입니다.")
    @Size(min = 2, max = 20)
    private String name;

    @Size(max = 50)
    private String position;

    @NotBlank(message = "휴대폰번호는 필수입니다.")
    @Pattern(regexp = "^\\d{2,3}-\\d{3,4}-\\d{4}$", message = "휴대폰번호 형식이 올바르지 않습니다.")
    private String phoneNumber;

    private int memberId;

    @NotBlank(message = "성별은 필수입니다.")
    @Pattern(regexp = "남|여", message = "성별은 남성 또는 여성만 가능합니다.")
    private String gender;
}
