package com.duoc.vehiculos.api.services;


import com.duoc.vehiculos.api.dto.VehiculoDTO;

import java.util.List;

public interface VehiculoService {
    List<VehiculoDTO> listarTodos();
    VehiculoDTO buscarPorId(Long id);
    VehiculoDTO guardar(VehiculoDTO vehiculoDTO);
    void eliminar(Long id);
}