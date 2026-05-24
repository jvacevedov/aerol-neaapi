package com.cohorte11.aerolineaProyecto.repository;

import com.cohorte11.aerolineaProyecto.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}
