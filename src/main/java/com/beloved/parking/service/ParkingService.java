package com.beloved.parking.service;

import com.beloved.parking.domain.CarOwner;
import com.beloved.parking.dto.CarOwnerDto;
import com.beloved.parking.repository.ParkingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ParkingService {

    private final ParkingRepository repository;

    public CarOwner registerCar(CarOwnerDto dto) {
        repository.findByCarNumber(dto.getCarNumber())
                .ifPresent(o -> { throw new IllegalArgumentException("이미 등록된 차량번호입니다."); });

        dto.setCarNumber(dto.getCarNumber().replaceAll("\\s",""));
        CarOwner owner = CarOwner.fromDto(dto);
        return repository.save(owner);
    }

    public Optional<CarOwner> findByCarNumber(String carNumber) {
        return repository.findByCarNumber(carNumber);
    }
}

