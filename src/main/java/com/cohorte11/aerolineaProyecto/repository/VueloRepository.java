package com.cohorte11.aerolineaProyecto.repository;

import com.cohorte11.aerolineaProyecto.model.Vuelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VueloRepository extends JpaRepository<Vuelo, Long> {
}
