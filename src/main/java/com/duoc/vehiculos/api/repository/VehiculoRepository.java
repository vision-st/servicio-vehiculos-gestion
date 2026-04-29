package com.duoc.vehiculos.api.repository;


import com.duoc.vehiculos.api.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    List<Vehiculo> findByMarcaIgnoreCase(String marca);
}