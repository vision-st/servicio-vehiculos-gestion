package com.duoc.vehiculos.api.services;


import com.duoc.vehiculos.api.dto.VehiculoDTO;
import com.duoc.vehiculos.api.model.Vehiculo;
import com.duoc.vehiculos.api.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    @Autowired
    private VehiculoRepository repository;

    @Override
    public List<VehiculoDTO> listarTodos() {
        return repository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VehiculoDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public VehiculoDTO guardar(VehiculoDTO dto) {
        Vehiculo vehiculo = new Vehiculo();
        // En un proyecto real, usa MapStruct o ModelMapper para esto
        vehiculo.setMarca(dto.getMarca());
        vehiculo.setModelo(dto.getModelo());
        vehiculo.setAnio(dto.getAnio());
        vehiculo.setPatente(dto.getPatente());

        Vehiculo guardado = repository.save(vehiculo);
        return convertToDTO(guardado);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    private VehiculoDTO convertToDTO(Vehiculo v) {
        VehiculoDTO dto = new VehiculoDTO();
        dto.setId(v.getId());
        dto.setMarca(v.getMarca());
        dto.setModelo(v.getModelo());
        dto.setAnio(v.getAnio());
        dto.setPatente(v.getPatente());
        return dto;
    }
}