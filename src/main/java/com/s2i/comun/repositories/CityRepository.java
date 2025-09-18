package com.s2i.comun.repositories;

import com.s2i.comun.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {
}
