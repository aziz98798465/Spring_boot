package com.example.autolocapi.repository;

import com.example.autolocapi.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    // Scenario 14
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scenario 15
    List<Reservation> findByDateFinBefore(LocalDate date);
}