package com.cohorte11.aerolineaProyecto.repository;

import com.cohorte11.aerolineaProyecto.model.Pasajero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PasajeroRepository extends JpaRepository<Pasajero, Long> {
}
