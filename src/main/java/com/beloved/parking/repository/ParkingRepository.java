package com.beloved.parking.repository;

import com.beloved.parking.domain.CarOwner;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingRepository extends JpaRepository<CarOwner, Long> {
    Optional<CarOwner> findByCarNumber(String carNumber);
}
