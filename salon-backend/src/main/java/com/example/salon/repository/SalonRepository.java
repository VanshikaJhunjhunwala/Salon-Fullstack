package com.example.salon.repository;

import com.example.salon.entity.Salon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalonRepository extends JpaRepository<Salon,Long> {
}
